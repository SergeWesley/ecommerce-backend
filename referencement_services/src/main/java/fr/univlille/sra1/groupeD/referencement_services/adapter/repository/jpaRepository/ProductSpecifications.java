package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductType;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class ProductSpecifications {
	
	public static Specification<ProductEntity> hasCategories(List<String> categories) {
	    return (root, query, cb) -> {
	        if (categories == null || categories.isEmpty()) return null;
	        Join<ProductEntity, CategoryEntity> join = root.join("categories");
	        query.distinct(true);
	        
	        return join.get("name").in(categories);
	    };
	}

    public static Specification<ProductEntity> hasBrands(List<String> brands) {
        return (root, query, cb) -> {
            if (brands == null || brands.isEmpty()) return null;
        
            // Join sur la collection ElementCollection "brands"
            Join<ProductEntity, String> brandJoin = root.join("brands", JoinType.INNER);
            query.distinct(true);
            
            return brandJoin.in(brands);
        };
    }
    
	public static Specification<ProductEntity> hasReferences(List<String> references) {
	    return (root, query, cb) -> {
	        if (references == null || references.isEmpty()) return null;
	        return root.get("reference").in(references);
	    };
	}
	
	public static Specification<ProductEntity> nameContains(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }
	
    public static Specification<ProductEntity> referenceStartsWith(String reference) {
        return (root, query, cb) -> {
            if (reference == null || reference.isEmpty()) return null;
            return cb.like(cb.lower(root.get("reference")), reference.toLowerCase() + "%");
        };
    }

    /**
     * Only products that can be purchased by clients:
     * - Classic products: at least one stock entry with qty > 0
     * - PERISHABLE products: at least one stock entry with qty > 0 and expirationDate > now + 5 days
     */
    public static Specification<ProductEntity> hasAvailableForPurchase() {
        return (root, query, cb) -> {
            // Join stock entries (left join to keep distinct root filtering)
            Join<ProductEntity, StockEntity> stockJoin = root.join("stock", JoinType.LEFT);
            query.distinct(true);

            Date fiveDaysFromNow = Date.from(LocalDate.now().plusDays(5)
                    .atStartOfDay(ZoneId.systemDefault()).toInstant());

            var qtyPositive = cb.greaterThan(stockJoin.get("qty"), 0);

            var classic = cb.and(
                    cb.equal(root.get("type"), ProductType.Classic),
                    qtyPositive
            );

            var perishable = cb.and(
                    cb.equal(root.get("type"), ProductType.PERISHABLE),
                    qtyPositive,
                    cb.greaterThan(stockJoin.get("expirationDate"), fiveDaysFromNow)
            );

            return cb.or(classic, perishable);
        };
    }

    public static Specification<ProductEntity> hasPromotionId(Long promotionId) {
        return (root, query, cb) -> {
            if (promotionId == null) return null;
            return cb.equal(root.get("promotionId"), promotionId);
        };
    }

}
