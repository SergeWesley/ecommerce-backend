package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.UpdateStockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.StockResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

@Mapper(componentModel = "spring")
public interface StockMapper {
	
	@Mapping(target = "product", ignore = true)
	Stock toDomain(StockEntity stockEntity);

	default Stock toDomain(StockEntity stockEntity, Product product) {
		Stock stock = toDomain(stockEntity);
		stock.setProduct(product);
		return stock;
	}

	Stock toDomain(UpdateStockRequest stock);
		
	public List<Stock> toDomainList(List<StockResponse> stocks);
	
	public List<Stock> stockEntityToStockDomain(List<StockEntity> stocks);

	@Mapping(target = "product", ignore = true)
	StockEntity toEntity(UpdateStockRequest updateStockRequest);
	
	@Mapping(target = "product", ignore = true)
	StockEntity toEntity(StockRequest StockRequest);

	@Mapping(target = "product", ignore = true)
	StockEntity toEntity(Stock stock);

	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	StockResponse toResponse(StockEntity stock);

	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	StockResponse toResponse(Stock stock);

	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	List<StockResponse> stockDomaintoResponseList(List<Stock> stocks);

	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	List<StockResponse> stockEntitytoResponseList(List<StockEntity> stocks);

	List<StockEntity> stockDomaintoEntities(List<Stock> stocks);
}

