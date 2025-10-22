package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.*;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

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

        // recupère le prix individuel et applique les eventuels promo
        for (Map.Entry<String, List<String>> entry : groupedItems.entrySet()) {
            String key = entry.getKey();               // ex: "PROD-YN"
            List<String> items = entry.getValue();     // ex: ["PROD-YN-123", "PROD-YN-456"]

            List<Product> products = this.productServicePort.searchProductByRefOnly(items);

            //XPlusOneFreePromotion
            XPlusOneFreePromotion xPromo = this.xPlusOneFreePromotionService.findByProductRefActive(key);
            if (xPromo != null && products.size() > xPromo.getX()) {
                Product cheapestProduct = Collections.min(products, Comparator.comparing(Product::getPrice));
                cheapestProduct.setPrice(0f);
                products.remove(cheapestProduct);
                productsToPay.add(cheapestProduct);

                int toRemove = Math.min(xPromo.getX(), products.size()); // éviter IndexOutOfBounds
                for (int i = 0; i < toRemove; i++) {
                    productsToPay.add(products.removeFirst());
                }
            }

            //SecondAtPercentagePromotion
            SecondAtPercentagePromotion secondeAtPromo = this.secondAtPercentagePromotionService.findByProductRefActive(key);
            if(secondeAtPromo != null && products.size() >= 2){
                Product cheapestProduct = Collections.min(products, Comparator.comparing(Product::getPrice));
                cheapestProduct.setPrice(cheapestProduct.getPrice() * (1 - secondeAtPromo.getPercentageDiscount().floatValue() / 100));
                productsToPay.add(cheapestProduct);
                products.remove(cheapestProduct);
                // Le suivant (le plus cher) reste à plein prix
                productsToPay.add(products.removeFirst());
            }
            
            //XforYAmountPromotion
            XforYAmountPromotion xyPromo = this.xforYAmountPromotionService.findByProductRefActive(key);
            if (xPromo == null && xyPromo != null && products.size() >= xyPromo.getY()) {
                int toRemove = Math.min(xyPromo.getX(), products.size());
                Product removed = products.removeFirst();
                removed.setPrice(xyPromo.getY());
                productsToPay.add(removed);
                for (int i = 1; i < toRemove; i++) {
                    removed = products.removeFirst();
                    removed.setPrice(0f);
                    productsToPay.add(removed);
                }
            }
            //on ajoute les derniers produits du groupe qui ont eu aucune promo
            productsToPay.addAll(products);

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

        float total = 0f;
        Map<String, List<String>> groupedItems = cart.getItems().stream()
        .collect(Collectors.groupingBy(item -> {
            int lastDash = item.lastIndexOf('-');
            return lastDash > 0 ? item.substring(0, lastDash) : item;
        }));

        // recupère le prix individuel et applique les eventuels promo
        total = this.getPriceOfProductsAfterSpecialPromo(cart);

        // applique les promo du Cart
        if (cart.getSimplePromotions() != null) {
            for (SimplePromotion promoOnCart : cart.getSimplePromotions()) {
                if(promoOnCart.getDiscountValue() != null){
                    total -= promoOnCart.getDiscountValue().floatValue();
                } else {
                    int discountPercentage = promoOnCart.getDiscountPercentage().intValue() ;
                    total = total * (1 - (float) discountPercentage / 100);
                }
            }
        }
        return total;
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
