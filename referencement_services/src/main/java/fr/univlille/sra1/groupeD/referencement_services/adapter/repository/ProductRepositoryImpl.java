package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.ProductJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.ProductSpecifications;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Repository
public class ProductRepositoryImpl implements ProductRepository{
	
	private final ProductJPARepository jpaRepo;

	public ProductRepositoryImpl(ProductJPARepository jpaRepo) {
		this.jpaRepo = jpaRepo;
	}
	
	@Override
	public ProductEntity findById(Long id) {
		return this.jpaRepo.findById(id).orElseThrow(
				() -> new EntityNotFoundException("Product " + id + " not found"));
	}
	
	@Override
	public ProductEntity findByReference(String reference) {
		return this.jpaRepo.findByReference(reference)
				.orElseThrow(() -> new EntityNotFoundException("Product " + reference + " not found"));
	}
	
	@Override
	public boolean hasEnoughStockForRequestedQty(String productRef, int requestedQty) {
		return this.jpaRepo.hasEnoughStockForRequestedQty(productRef, requestedQty);
	}

	@Override
    public Page<ProductEntity> searchProduct(List<String> categories, List<String> brands, String name, String reference, Long promotionId, int page) {
        Specification<ProductEntity> spec = ProductSpecifications.hasCategories(categories);
        spec = spec == null ? ProductSpecifications.hasBrands(brands) : spec.and(ProductSpecifications.hasBrands(brands));
        spec = spec == null ? ProductSpecifications.nameContains(name) : spec.and(ProductSpecifications.nameContains(name));
        spec = spec == null ? ProductSpecifications.referenceStartsWith(reference) : spec.and(ProductSpecifications.referenceStartsWith(reference));
        spec = spec == null ? ProductSpecifications.hasPromotionId(promotionId) : spec.and(ProductSpecifications.hasPromotionId(promotionId));
        spec = spec == null ? ProductSpecifications.hasAvailableForPurchase() : spec.and(ProductSpecifications.hasAvailableForPurchase());
        Pageable pageable = PageRequest.of(0, page);
        return jpaRepo.findAll(spec, pageable);
    }
	
	@Override
	public Page<ProductEntity> searchProductByRefOnly(List<String> references, int page) {
		Specification<ProductEntity> spec = ProductSpecifications.hasReferences(references);
		Pageable pageable = PageRequest.of(0, page);
        return jpaRepo.findAll(spec, pageable);
	}

	@Override
	public ProductEntity save(ProductEntity entity) {
		return this.jpaRepo.save(entity);
	}
	
	@Override
	public void delete(Long id) {
		this.jpaRepo.deleteById(id);
	}

	@Override
	@Transactional
	public boolean modify(Long id, ProductRequest request) {
		 ProductEntity entity = this.jpaRepo.findById(id)
				 .orElseThrow(() -> new EntityNotFoundException("Product " + id + " not found"));
		 this.transfertFieldsValuesFromRequestToEntity(entity, request);
		 return true;
	}
	
	/**
	 * Copy non null Field from the object request to the object entity.
	 * @param entity
	 * @param request
	 */
	public void transfertFieldsValuesFromRequestToEntity(Object entity, Object request) {
		Field[] requestFieldList = request.getClass().getDeclaredFields();
		for (Field f : requestFieldList) {
			f.setAccessible(true);
			try {
				Object value = f.get(request);
				if (value != null) {
					String fieldName = f.getName();
					Field entityField = entity.getClass().getDeclaredField(fieldName);
					entityField.setAccessible(true);
	                if (entityField.getType().isAssignableFrom(f.getType())) {
	                    entityField.set(entity, value);
	                }
				}
			} catch (NoSuchFieldException | IllegalAccessException e) {
                continue;
            }
			
		}
	}

	@Override
	@Transactional
	public boolean mergeDetachedProductWithNewCategories(Long id, ProductEntity detachedProduct,
			Set<CategoryEntity> newCategories) {
		ProductEntity product = this.findById(id);
		product.setName(detachedProduct.getName());
		product.setPrice(detachedProduct.getPrice());
		product.setReference(detachedProduct.getReference());
		product.setType(detachedProduct.getType());
		product.setCategories(newCategories);
		return true;
	}
	
}
