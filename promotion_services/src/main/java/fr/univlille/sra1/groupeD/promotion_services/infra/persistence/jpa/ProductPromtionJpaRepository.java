package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.ProductPromotionEntity;

public interface ProductPromtionJpaRepository extends JpaRepository<ProductPromotionEntity, Long> {}
