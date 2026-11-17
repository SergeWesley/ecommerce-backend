package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.*;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

import fr.univlille.sra1.groupeD.promotion_services.domain.service.CartPricingDomainService;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.SpecialPromotionRule;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.XPlusOneFreeRule;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.SecondAtPercentageRule;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.XforYAmountRule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceConflictException;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;

@Service
/**
 * Service pour la gestion des paniers (Cart).
 * Permet de créer, récupérer et manipuler les paniers et leurs articles.
 */
public class CartService {

    @Autowired
    private SimplePromotionService simplePromotionService;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private  SimplePromotionRepository promotionRepository;

    @Autowired
    private ProductServicePort productServicePort;

    @Autowired
    private XPlusOneFreePromotionService xPlusOneFreePromotionService;

    @Autowired
    private XforYAmountPromotionService xforYAmountPromotionService;

    @Autowired
    private SecondAtPercentagePromotionService secondAtPercentagePromotionService;

    @Autowired
    private UserService userService;

    @Autowired
    private CartPricingDomainService cartPricingDomainService;

    /**
     * Récupère tous les paniers existants.
     * @return liste des paniers
     */
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    /**
     * Récupère un panier par son identifiant.
     * @param id identifiant du panier
     * @return panier correspondant ou vide si non trouvé
     */
    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    /**
     * Crée un nouveau panier.
     * @param cart panier à créer
     * @return panier créé
     */
    public Cart createCart(Cart cart) {
        if(!(this.userService.userExists(cart.getUser().getId()))) throw new ResourceNotFoundException("User with id " + cart.getUser().getId() + " does not exist.");
        return cartRepository.save(cart);
    }

    /**
     * Ajoute un article au panier.
     * @param reference référence du produit
     * @param idCart identifiant du panier
     */
    public void addItem(String reference, Long idCart) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable"));

        if(!(this.productServicePort.existsByReference(reference))) throw new ResourceNotFoundException("Produit introuvable");
        if(cart.getItems().contains(reference))  throw new ResourceConflictException("Produit déjà présent dans le panier");
        cart.getItems().add(reference);
        this.cartRepository.save(cart);
    }

    /**
     * Retire un article du panier.
     * @param idProduct identifiant du produit
     * @param idCart identifiant du panier
     */
    public void removeItem(String reference, Long idCart) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable"));
        cart.getItems().remove(reference);
        this.cartRepository.save(cart);
    }

    /**
     * Calcule le prix total du panier en tenant compte des promotions.
     * @param idCart identifiant du panier
     * @return prix total
     */
    private Float getPriceOfProductsAfterSpecialPromo(Cart cart) {
        List<Product> productsToPay = new ArrayList<>();

        Map<String, List<String>> groupedItems = cart.getItems().stream()
            .collect(Collectors.groupingBy(item -> {
                int lastDash = item.lastIndexOf('-');
                return lastDash > 0 ? item.substring(0, lastDash) : item;
            }));

        for (Map.Entry<String, List<String>> entry : groupedItems.entrySet()) {
            String key = entry.getKey();
            List<String> items = entry.getValue();

            List<Product> products = this.productServicePort.searchProductByRefOnly(items);

            XPlusOneFreePromotion xPromo = this.xPlusOneFreePromotionService.findByProductRefActive(key);
            SecondAtPercentagePromotion secondeAtPromo = this.secondAtPercentagePromotionService.findByProductRefActive(key);
            XforYAmountPromotion xyPromo = this.xforYAmountPromotionService.findByProductRefActive(key);

            List<SpecialPromotionRule> rules = new ArrayList<>();
            if (xPromo != null) {
                rules.add(new XPlusOneFreeRule(xPromo));
            }
            if (secondeAtPromo != null) {
                rules.add(new SecondAtPercentageRule(secondeAtPromo));
            }
            if (xPromo == null && xyPromo != null) {
                rules.add(new XforYAmountRule(xyPromo));
            }

            List<Product> processed = this.cartPricingDomainService.applySpecialPromotionsToFamily(
                products, rules
            );
            productsToPay.addAll(processed);
        }
        return (float) productsToPay.stream()
            .mapToDouble(Product::getPrice)
            .sum();
    }

    /**
     * Calcule le prix total du panier en tenant compte des promotions du panier et des produits.
     * @param idCart identifiant du panier
     * @return prix total du panier
     * @throws ResourceNotFoundException si le panier n'est pas trouvé
     */
    public float getPrice(Long idCart) {
        Cart cart = cartRepository.findById(idCart)
            .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable"));

        float subTotal = this.getPriceOfProductsAfterSpecialPromo(cart);
        return this.cartPricingDomainService.applyCartPromotions(subTotal, cart.getSimplePromotions());
    }

    /**
     * Ajoute une promotion simple au panier.
     * @param idCart identifiant du panier
     * @param promoCode code de la promotion
     * @throws ResourceNotFoundException si le panier ou la promotion n'est pas trouvée
     */
    public void addPromoOnCart(Long idCart, Long promoCode) {
        SimplePromotion simplePromotion = this.simplePromotionService.findByCode(promoCode);
        if(simplePromotion.getCodeRemaining() < 0) throw new ResourceNotFoundException("Promo indisponible");
        if (simplePromotion.getStartDate().isAfter(LocalDate.now()) || simplePromotion.getEndDate().isBefore(LocalDate.now())) {
            throw new ResourceNotFoundException("La promotion n'est pas dans la fenêtre de validité");
        }

        Cart cart = cartRepository.findById(idCart)
            .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable"));

        List<Cart> existingCarts = cartRepository.findByUserId(cart.getUser().getId());


        boolean promoAlreadyUsed = existingCarts.stream()
            .filter(c -> c.getSimplePromotions() != null)  // filtre les paniers avec promotions non nulles
            .flatMap(c -> c.getSimplePromotions().stream())  // parcourt toutes les promotions de chaque panier de l'utilisateur
            .anyMatch(promo -> promo.getCode().equals(promoCode));

        if (promoAlreadyUsed) {
            throw new RuntimeException("Ce code promotionnel a déjà été utilisé par cet utilisateur");
        }

        // Initialise la liste si elle est null
        if (cart.getSimplePromotions() == null) {
            cart.setSimplePromotions(new ArrayList<>());
        }
        cart.getSimplePromotions().add(simplePromotion);
        simplePromotion.setCodeRemaining(simplePromotion.getCodeRemaining() - 1);


        cartRepository.save(cart);
        promotionRepository.save(simplePromotion);
    }
}
