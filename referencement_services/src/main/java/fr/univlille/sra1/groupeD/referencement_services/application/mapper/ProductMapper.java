package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ProductSearchResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, TypeMapper.class, StockMapper.class})
public interface ProductMapper {
	
	Product toDomain(ProductRequest productRequest);

	@Mapping(target = "stock", ignore = true)
	Product toDomain(ProductEntity productEntity);

	default Product toDomainWithStock(ProductEntity productEntity, StockMapper stockMapper) {
		Product product = toDomain(productEntity);
		if (productEntity.getStock() != null) {
			List<Stock> stockList = productEntity.getStock().stream()
					.map(se -> stockMapper.toDomain(se, product)) // inject product
					.collect(Collectors.toList());
			product.setStock(stockList);
		}
		return product;
	}

	ProductResponse toResponse(ProductEntity product);

	ProductSearchResponse toSearchResponse(Product product);

	ProductSearchResponse toSearchResponse(ProductEntity productEntity);

	ProductEntity toEntity(ProductRequest productRequest);

	ProductEntity toEntity(Product product);
}
