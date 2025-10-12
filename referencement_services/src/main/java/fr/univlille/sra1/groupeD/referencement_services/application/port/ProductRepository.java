package fr.univlille.sra1.groupeD.referencement_services.application.port;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;

@Repository
public interface ProductRepository {
	
	public ProductEntity findById(Long id);
	
	public ProductEntity findByReference(String reference);

	public Page<ProductEntity> searchProduct(
			List<String> categoriesRequest, 
			String name, 
			String reference,
			int page);

	public ProductEntity save(ProductEntity entity);

	public boolean modify(Long id, ProductRequest request);

	void delete(Long id);

}
