package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa;

import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.XPlusOneFreePromotionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface XPlusOneFreePromotionJpaRepository extends JpaRepository<XPlusOneFreePromotionEntity, Long> {

    @Query("SELECT a FROM XPlusOneFreePromotionEntity a JOIN a.productRefs p WHERE p = :productRef AND CURRENT_DATE BETWEEN a.startDate AND a.endDate")
    List<XPlusOneFreePromotionEntity> findByProductRefActive(@Param("productRef") String productRef);
}
