package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartItemEntity;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(target = "cartEntity", ignore = true)
    CartItemEntity toEntity(CartItem domain);

    CartItem toDomain(CartItemEntity entity);
}
