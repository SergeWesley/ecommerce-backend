package fr.univlille.sra1.groupeD.referencement_services.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Order;

@Mapper(componentModel = "spring", uses = {OrderLineMapper.class})
public interface OrderMapper {
	
	public Order toDomain(OrderRequest orderRequest);
	
	public OrderEntity toEntity(OrderRequest orderRequest);
	
	public OrderEntity toEntity(Order order);
	
	@Mapping(target = "numero", source = "id")
	public OrderResponse toResponse(OrderEntity orderEntity);
}

