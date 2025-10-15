package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.SimplePromotionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SimplePromotionJpaRepository extends JpaRepository<SimplePromotionEntity, Long> {
}
