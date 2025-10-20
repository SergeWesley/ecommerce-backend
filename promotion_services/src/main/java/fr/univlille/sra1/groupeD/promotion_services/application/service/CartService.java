package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;

@Service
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



    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public void addItem(String reference, Long idCart) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));

        if(!(this.productServicePort.existsByReference(reference))) throw new RuntimeException("Produit introuvable");

        cart.getItems().add(reference);
        this.cartRepository.save(cart);

    }

    public void removeItem(Long idProduct, Long idCart) {

    }

    private List<Product> appliedPromoOnCart(Cart cart) {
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
            XPlusOneFreePromotion xPromo = this.xPlusOneFreePromotionService.findByProductRef(key);
            if (xPromo != null && products.size() > xPromo.getX()) {
                Product cheapestProduct = Collections.min(products, Comparator.comparing(Product::getPrice));
                cheapestProduct.setPrice(0f);
                products.remove(cheapestProduct);
                productsToPay.add(cheapestProduct);

                int toRemove = Math.min(xPromo.getX(), products.size()); // éviter IndexOutOfBounds
                for (int i = 0; i < toRemove; i++) {
                    Product removed = products.removeFirst();
                    productsToPay.add(removed);
                }
            }

            //TODO le 2e à X%, le moins cher des deux.

            //XforYAmountPromotion
            XforYAmountPromotion xyPromo = this.xforYAmountPromotionService.findByProductRef(key);
            if (xPromo != null && products.size() >= xyPromo.getY()) {
                int toRemove = Math.min(xPromo.getX(), products.size());
                Product removed = products.removeFirst();
                removed.setPrice(xyPromo.getY());
                productsToPay.add(removed);
                for (int i = 1; i < toRemove; i++) {
                    removed = products.removeFirst();
                    removed.setPrice(0f);
                    productsToPay.add(removed);
                }
            }

        }
        return productsToPay;
    }

    public float getPrice(Long idCart) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));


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

        // applique les promo du Cart
        for (SimplePromotion promoOnCart : cart.getSimplePromotions()){
            if(promoOnCart.getDiscountValue() != null){
                total -= promoOnCart.getDiscountValue().floatValue();
            } else {
                float discountPercentage = (promoOnCart.getDiscountPercentage().floatValue() - 100) / 100 ;
                total = total * (1 - discountPercentage / 100);
            }
        }
        return total;
    }

    public void soldCart(Integer idCart, Integer price) {

    }

    public void addPromoOnCart(Long idCart, Long promoCode) {

        SimplePromotion simplePromotion = this.simplePromotionService.findByCode(promoCode);
        if(simplePromotion.getCodeRemaining() < 0) throw new RuntimeException("Promo indisponible");
        if (simplePromotion.getStartDate().isAfter(LocalDate.now())
                || simplePromotion.getEndDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("La promotion n'est pas dans la fenêtre de validité");
        }

        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));

        List<Cart> existingCarts = cartRepository.findByUserId(cart.getUser().getId());


        boolean promoAlreadyUsed = existingCarts.stream()
                .flatMap(c -> c.getSimplePromotions().stream())  // parcourt toutes les promotions de chaque panier de l'utilisateur
                .anyMatch(promo -> promo.getCode().equals(promoCode));

        if (promoAlreadyUsed) {
            throw new RuntimeException("Ce code promotionnel a déjà été utilisé par cet utilisateur");
        }

        cart.getSimplePromotions().add(simplePromotion);
        simplePromotion.setCodeRemaining(simplePromotion.getCodeRemaining() - 1);


        cartRepository.save(cart);
        promotionRepository.save(simplePromotion);
    }
  
}
