package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;

public interface ProductJPARepository extends JpaRepository<ProductEntity, Long>, JpaSpecificationExecutor<ProductEntity>{

	Optional<ProductEntity> findByReference(String reference);
		
	@Query("""
		    SELECT CASE WHEN SUM(s.qty) >= :requestedQty THEN true ELSE false END
		    FROM StockEntity s
		    WHERE s.product.reference = :productRef
		""")
	boolean hasEnoughStockForRequestedQty(@Param("productRef") String productRef, @Param("requestedQty") int requestedQty);
}
