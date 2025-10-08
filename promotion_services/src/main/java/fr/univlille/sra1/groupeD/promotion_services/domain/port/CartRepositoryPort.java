package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.CartEntity;

public interface CartRepositoryPort {
    Optional<CartEntity> findById(Long id);
    List<CartEntity> findAll();
    CartEntity save(CartEntity cartEntity);
}
