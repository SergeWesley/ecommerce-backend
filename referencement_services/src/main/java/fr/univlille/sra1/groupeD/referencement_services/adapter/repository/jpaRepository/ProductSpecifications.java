package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;

public class ProductSpecifications {
	
	public static Specification<ProductEntity> nameStartsWith(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("name")), name.toLowerCase() + "%");
        };
    }
	
    public static Specification<ProductEntity> hasCategories(List<String> categories) {
    return (root, query, cb) -> {
        if (categories == null || categories.isEmpty()) return null;
        var join = root.join("categories");
        return join.get("name").in(categories);
    };
    }

    public static Specification<ProductEntity> referenceStartsWith(String reference) {
    return (root, query, cb) -> {
        if (reference == null || reference.isEmpty()) return null;
        return cb.like(cb.lower(root.get("reference")), reference.toLowerCase() + "%"); // <= "reference", pas "name"
    };
    }

}
