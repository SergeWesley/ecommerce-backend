package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import jakarta.persistence.criteria.Join;

public class ProductSpecifications {
	
<<<<<<< HEAD
	public static Specification<ProductEntity> nameStartsWith(String name) {
=======
	public static Specification<ProductEntity> hasCategories(List<String> categories) {
	    return (root, query, cb) -> {
	        if (categories == null || categories.isEmpty()) return null;
	        Join<ProductEntity, CategoryEntity> join = root.join("categories");
	        query.distinct(true);
	        
	        return join.get("name").in(categories);
	    };
	}
	
	public static Specification<ProductEntity> nameContains(String name) {
>>>>>>> origin/develop
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }
	
<<<<<<< HEAD
    public static Specification<ProductEntity> hasCategories(List<String> categories) {
    return (root, query, cb) -> {
        if (categories == null || categories.isEmpty()) return null;
        var join = root.join("categories");
        return join.get("name").in(categories);
    };
=======
	public static Specification<ProductEntity> referenceStartsWith(String reference) {
        return (root, query, cb) -> {
            if (reference == null || reference.isEmpty()) return null;
            return cb.like(cb.lower(root.get("reference")), reference.toLowerCase() + "%");
        };
>>>>>>> origin/develop
    }

    public static Specification<ProductEntity> referenceStartsWith(String reference) {
    return (root, query, cb) -> {
        if (reference == null || reference.isEmpty()) return null;
        return cb.like(cb.lower(root.get("reference")), reference.toLowerCase() + "%"); 
    };
    }

}
