package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.ExpiredStockResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.StockResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;

@Mapper(componentModel = "spring")
public interface StockMapper {
	
	public Stock toDomain(StockEntity stockEntity);
	
	public StockEntity toEntity(StockRequest stockRequest);
	
	public ExpiredStockResponse toExpiredStockResponse(Stock Stock);
	
	public StockResponse toReponse(StockEntity stock);

}
