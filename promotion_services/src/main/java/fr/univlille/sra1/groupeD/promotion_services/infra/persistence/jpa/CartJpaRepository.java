package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartEntity;

public interface CartJpaRepository extends JpaRepository<CartEntity, Long>  
{
    List<CartEntity> findByUserId(Long id);
}
