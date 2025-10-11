package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepositoryPort) {
        this.cartRepository = cartRepositoryPort;
    }

    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }

    public Optional<Cart> getCartById(Long id) {
        return cartRepository.findById(id);
    }

    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public void addItem(Long idProduct, Long idCart) {
    }

    public void removeItem(Long idProduct, Long idCart) {

    }

    public Float getPrice(Integer idCart) {
        return null; //TODO
    }

    public void soldCart(Integer idCart, Integer price) {

    }
  
}
