package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.StockResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

@Mapper(componentModel = "spring")
public interface StockMapper {
	
	@Mapping(target = "product", ignore = true)
	public Stock toDomain(StockEntity stockEntity);
	
	public List<Stock> toDomainList(List<StockResponse> Stock);
	
	public StockEntity toEntity(StockRequest stockRequest);
	
	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	public List<StockResponse> stockDomaintoResponseList(List<Stock> stock);
	
	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	public List<StockResponse> stockEntitytoResponseList(List<StockEntity> stock);
	
	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	public StockResponse toResponse(StockEntity stock);
	
	@Mapping(target = "productReference", source = "product.reference")
	@Mapping(target = "productName", source = "product.name")
	public StockResponse toResponse(Stock stock);



}
