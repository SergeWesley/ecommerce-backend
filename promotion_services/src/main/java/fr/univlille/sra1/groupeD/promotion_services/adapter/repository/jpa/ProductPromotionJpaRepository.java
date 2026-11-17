package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.ProductPromotionEntity;

public interface ProductPromotionJpaRepository extends JpaRepository<ProductPromotionEntity, Long> {

    @Query("SELECT p FROM ProductPromotionEntity p WHERE :today BETWEEN p.startDate AND p.endDate")
    List<ProductPromotionEntity> findActivePromotions(@Param("today") LocalDate today);   
}
