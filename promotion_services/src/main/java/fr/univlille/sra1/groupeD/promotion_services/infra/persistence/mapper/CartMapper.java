package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartEntity;

@Mapper(componentModel = "spring", uses = {UserMapper.class, CartItemMapper.class})
public interface CartMapper {

    @Mapping(target = "items", source = "items")
    Cart toDomain(CartEntity entity);

    @Mapping(target = "items", source = "items")
    CartEntity toEntity(Cart domain);   
}
