package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.CartEntity;

public interface CartJpaRepository extends JpaRepository<CartEntity, Long>  
{
    List<CartEntity> findByUserId(Long id);
}
