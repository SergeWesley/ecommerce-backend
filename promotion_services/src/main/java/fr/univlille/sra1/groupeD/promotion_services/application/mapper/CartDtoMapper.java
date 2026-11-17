package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.CartRequestDto;

@Mapper(componentModel = "spring")
public interface CartDtoMapper {
       
    Cart toDomain(CartRequestDto dto);

}
