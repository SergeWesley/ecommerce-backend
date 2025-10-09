package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;

public interface CartRepository {
    Optional<Cart> findById(Long id);
    List<Cart> findAll();
    Cart save(Cart cart);
    void deleteById(Long id);
    Optional<Cart> findByUserId(Long userId);
}
