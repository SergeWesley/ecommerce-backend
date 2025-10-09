package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.CartItemRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.CartItemResponseDto;

@Mapper(componentModel = "spring")
public interface CartItemDtoMapper {

    CartItem toDomain(CartItemRequestDto dto);

    CartItemResponseDto toDto(CartItem domain);
}
