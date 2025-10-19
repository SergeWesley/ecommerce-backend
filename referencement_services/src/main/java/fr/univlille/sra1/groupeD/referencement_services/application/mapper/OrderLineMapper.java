package fr.univlille.sra1.groupeD.referencement_services.application.mapper;


import java.util.List;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderLineRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.OrderLine;

@Mapper(componentModel = "spring")
public interface OrderLineMapper {
	
	public OrderLine toDomain(OrderLineRequest orderLineRequest);
	
	public List<OrderLine> toDomain(List<OrderLineRequest> orderLineRequests);
	
	public OrderLineEntity toEntity(OrderLineRequest orderLineRequest);
	
	public OrderLineEntity toEntity(OrderLine orderLine);
	
	public List<OrderLineEntity> toEntityFromDomains(List<OrderLine> orderLines);
	
	public List<OrderLineEntity> toEntityFromRequests(List<OrderLineRequest> orderLineRequests);
	
	public OrderResponse toResponse(OrderLineEntity orderLineEntity);
	
	public List<OrderLineEntity> toResponseFromEntities(List<OrderLineEntity> orderLineEntities);

}
