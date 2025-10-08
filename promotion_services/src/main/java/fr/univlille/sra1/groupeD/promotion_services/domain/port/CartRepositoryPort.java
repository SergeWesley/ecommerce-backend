package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.Cart;

public interface CartRepositoryPort {
    Optional<Cart> findById(Long id);
    List<Cart> findAll();
    Cart save(Cart cart);
}
