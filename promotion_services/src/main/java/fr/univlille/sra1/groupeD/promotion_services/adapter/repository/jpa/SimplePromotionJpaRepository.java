package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.SimplePromotionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SimplePromotionJpaRepository extends JpaRepository<SimplePromotionEntity, Long> {}
