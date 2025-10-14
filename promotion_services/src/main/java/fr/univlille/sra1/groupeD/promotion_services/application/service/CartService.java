package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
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
    private  ProductPromotionService  productService;



    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public void addItem(Long idProduct, Long idCart, int quantity) {
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));


        List<ProductPromotion> productsPromotion = this.productService.getAllProductPromotionsByReference(idProduct);


        // Nouveau produit : on crée un nouvel item

        for (int i = 0; i < quantity; i++) {
            CartItem newItem = new CartItem();
            newItem.setProductId(idProduct);
            newItem.setUnitPrice(BigDecimal.valueOf(0)); //TODO recup le prix de l'article sans reduc
            newItem.setAppliedDiscount(BigDecimal.valueOf(0));
            System.out.println(idProduct);
            newItem.setAppliedDiscount(newItem.getAppliedDiscount().add(productsPromotion.getFirst().getReductionValeur()));
            productsPromotion.removeFirst();
            cart.getItems().add(newItem);
            System.out.println(cart.getNumberOfProductsFromReference(idProduct));


        }



        this.cartRepository.save(cart);
    }





    public void removeItem(Long idProduct, Long idCart) {

    }

    public Float getPrice(Integer idCart) {
        return null; //TODO
    }

    public void soldCart(Integer idCart, Integer price) {

    }

    public void addPromoOnCart(Long idCart, Long promoCode) {
        SimplePromotion simplePromotion = this.simplePromotionService.findByCode(promoCode);
        Cart cart = cartRepository.findById(idCart)
                .orElseThrow(() -> new RuntimeException("Panier introuvable"));
        cart.setSimplePromotion(simplePromotion);
        if(simplePromotion.getCodeRemaining() < 0) throw new RuntimeException("Promo indisponible");
        if(simplePromotion.getValueToReduce() != null){
            cart.setAmountAfterDiscount(cart.getAmountAfterDiscount().min(BigDecimal.valueOf(simplePromotion.getValueToReduce())));

        } else {
            cart.setAmountAfterDiscount(cart.getAmountAfterDiscount().multiply(BigDecimal.valueOf(simplePromotion.getPercentage() / 100)));
        }

        cartRepository.save(cart);
        promotionRepository.save(simplePromotion);
    }
  
}
