package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;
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

    public Float getPrice(Integer idCart) {
        return null; //TODO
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
