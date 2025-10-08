package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepositoryPort;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.Cart;

@Service
public class CartService {

    private final CartRepositoryPort cartRepository;

    public CartService(CartRepositoryPort cartRepositoryPort) {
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
}
