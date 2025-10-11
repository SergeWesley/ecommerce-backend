package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.CartRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.CartResponseDto;

@Mapper(componentModel = "spring", uses = {CartItemDtoMapper.class})
public interface CartDtoMapper {
       
    Cart toDomain(CartRequestDto dto);
    
    CartResponseDto toDto(Cart domain);
}
