package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepositoryPort;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.CartEntity;

@Service
public class CartService {

    private final CartRepositoryPort cartRepository;

    public CartService(CartRepositoryPort cartRepositoryPort) {
        this.cartRepository = cartRepositoryPort;
    }

    public List<CartEntity> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<CartEntity> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public CartEntity createCart(CartEntity cartEntity) {
        return cartRepository.save(cartEntity);
    }

    public void addProduct(Integer idProduct, Integer idCart) {
    }

    public void removeProduct(Integer idProduct, Integer idCart) {
    }

    public void addPromotion(MarketingOperation promotion) {
    }

    public Float getPrice(Integer idCart) {
        return null; //TODO
    }

    public void soldCart(Integer idCart, Integer price) {
    }



    /*
    public void addPromotion(MarketingOperation promotion){}

    Float getPrice(Integer idCart);

    void soldCart(Integer idCart, Integer price);

    */
  
}
