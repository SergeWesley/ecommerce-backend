package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import org.springframework.stereotype.Component;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.CartItemEntity;

@Component
public class CartMapper {
    
    private final UserMapper userMapper = new UserMapper();

    public Cart toDomain(CartEntity entity) {
        if (entity == null) return null;

        Set<CartItem> items = entity.getItems().stream()
            .map(this::itemToDomain)
            .collect(Collectors.toSet());

        return new Cart(
            entity.getId(),
            userMapper.toDomain(entity.getUser()),
            entity.getAmountBeforeDiscount(),
            entity.getAmountAfterDiscount(),
            items
        );
    }

    public CartEntity toEntity(Cart domain) {   
        if (domain == null) return null;

        CartEntity entity = new CartEntity();
        entity.setId(domain.getId());
        entity.setUser(userMapper.toEntity(domain.getUser()));

        Set<CartItemEntity> itemEntities = domain.getItems().stream()
            .map(item -> itemToEntity(item))
            .collect(Collectors.toSet());

        entity.setItems(itemEntities);


        return entity;
    }

    private CartItem itemToDomain(CartItemEntity entity) {
        if (entity == null) return null;
        
        return new CartItem(
            entity.getId(),
            entity.getProductId(),
            entity.getQuantite(),
            entity.getUnitPrice(),
            entity.getAppliedDiscount()
        );
    }

    private CartItemEntity itemToEntity(CartItem domain) {
        CartItemEntity entity = new CartItemEntity();
        entity.setId(domain.getId());
        entity.setCartEntity(null);
        entity.setProductId(domain.getProductId());
        entity.setQuantite(domain.getQuantite());
        entity.setUnitPrice(domain.getUnitPrice());
        entity.setAppliedDiscount(domain.getAppliedDiscount());
        return entity;
    }

}
