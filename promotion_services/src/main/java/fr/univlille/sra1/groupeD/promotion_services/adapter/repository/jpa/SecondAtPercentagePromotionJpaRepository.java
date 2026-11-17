package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.SecondAtPercentagePromotionEntity;

public interface SecondAtPercentagePromotionJpaRepository extends JpaRepository<SecondAtPercentagePromotionEntity, Long> {

    @Query("SELECT p FROM SecondAtPercentagePromotionEntity p WHERE :today BETWEEN p.startDate AND p.endDate")
    List<SecondAtPercentagePromotionEntity> findActivePromotions(@Param("today") LocalDate today);

    @Query("SELECT a FROM SecondAtPercentagePromotionEntity a JOIN a.productRefs p WHERE p = :productRef AND CURRENT_DATE BETWEEN a.startDate AND a.endDate")
    List<SecondAtPercentagePromotionEntity> findByProductRefActive(@Param("productRef") String productRef);

}
