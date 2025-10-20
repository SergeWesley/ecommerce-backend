package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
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

        cart.getItems().add(reference);
        this.cartRepository.save(cart);

    }

    /**
     * Retire un article du panier.
     * @param idProduct identifiant du produit
     * @param idCart identifiant du panier
     */
    public void removeItem(Long idProduct, Long idCart) {

    }

    /**
     * Calcule le prix total du panier en tenant compte des promotions.
     * @param idCart identifiant du panier
     * @return prix total
     */
    public float getPrice(Long idCart) {
        Cart cart = cartRepository.findById(idCart)
            .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable"));

        float total = 0f;
        Map<String, List<String>> groupedItems = cart.getItems().stream()
        .collect(Collectors.groupingBy(item -> {
            int lastDash = item.lastIndexOf('-');
            return lastDash > 0 ? item.substring(0, lastDash) : item;
        }));

        // recupère le prix individuel et applique les eventuels promo
        for (Map.Entry<String, List<String>> entry : groupedItems.entrySet()) {
            String key = entry.getKey();               // ex: "PROD-YN"
            List<String> items = entry.getValue();     // ex: ["PROD-YN-123", "PROD-YN-456"]

            List<Product> products = this.productServicePort.searchProductByRefOnly(items);

            //XPlusOneFreePromotion
            XPlusOneFreePromotion xPromo = this.xPlusOneFreePromotionService.findByProductRef(key);
            if (xPromo != null && products.size() > xPromo.getX()) {
                Product cheapestProduct = Collections.min(products, Comparator.comparing(Product::getPrice));
                products.remove(cheapestProduct);
            }

            for (Product p : products) {
                total += p.getPrice();
            }
        }

        // applique le spromo du Cart
        if (cart.getSimplePromotions() != null) {
            for (SimplePromotion promoOnCart : cart.getSimplePromotions()) {
                if(promoOnCart.getDiscountValue() != null){
                    total -= promoOnCart.getDiscountValue().floatValue();
                } else {
                    float discountPercentage = (promoOnCart.getDiscountPercentage().floatValue() - 100) / 100 ;
                    total = total * (1 - discountPercentage / 100);
                }
            }
        }
        return total;
    }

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
