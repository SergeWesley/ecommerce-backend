package fr.univlille.sra1.groupeD.referencement_services.application.port;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.CategoryEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;

public interface ProductRepository {
	
	public ProductEntity findById(Long id);
	
	public ProductEntity findByReference(String reference);
	
	boolean hasEnoughStockForRequestedQty(String productRef, int requestedQty);

	public Page<ProductEntity> searchProduct(
        List<String> categoriesRequest, 
        List<String> brandsRequest,
        String name, 
        String reference,
        Long promotionId,
        int page
    );
	
	public Page<ProductEntity> searchProductByRefOnly(List<String> references, int page);

	public ProductEntity save(ProductEntity entity);

	public boolean modify(Long id, ProductRequest request);

	void delete(Long id);
	
	public boolean mergeDetachedProductWithNewCategories(Long id, ProductEntity detachedProduct, Set<CategoryEntity> newCategories);


}
