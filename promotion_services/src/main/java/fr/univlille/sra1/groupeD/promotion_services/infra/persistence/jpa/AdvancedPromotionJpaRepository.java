package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.AdvancedPromotionEntity;

public interface AdvancedPromotionJpaRepository extends JpaRepository<AdvancedPromotionEntity, Long> { 

    @Query("SELECT p FROM AdvancedPromotionEntity p WHERE :today BETWEEN p.startDate AND p.endDate")
    List<AdvancedPromotionEntity> findActivePromotions(@Param("today") LocalDate today);  
}
