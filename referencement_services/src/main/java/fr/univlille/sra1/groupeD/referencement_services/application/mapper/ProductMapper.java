package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductSearchResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, TypeMapper.class, StockMapper.class})
public interface ProductMapper {
	
	public Product toDomain(ProductRequest productRequest);
	
	public Product toDomain(ProductEntity productEntity);
	
	public ProductResponse toResponse(ProductEntity product);
	
	public ProductSearchResponse toSearchResponse(Product product);
	
	public ProductSearchResponse toSearchResponse(ProductEntity productEntity);
	
	public ProductEntity toEntity(ProductRequest productRequest);

	public ProductEntity toEntity(Product product);
		
}
