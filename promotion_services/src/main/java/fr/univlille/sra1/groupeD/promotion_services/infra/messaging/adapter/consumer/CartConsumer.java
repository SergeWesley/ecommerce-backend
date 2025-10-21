package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.adapter.consumer;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.UserDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.UserDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.CartDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.CartRequestDto;

@Component
public class CartConsumer {

    private final CartService cartService;
    private final UserDtoMapper mapper;

    public CartConsumer(
        CartService cartService,
        UserDtoMapper mapper
    ) {
        this.cartService = cartService;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "cart.create", groupId = "cart-service", containerFactory = "cartKafkaListenerContainerFactory")
    public void consumeCreate(UserDto userDto) {
        User user = mapper.toDomain(userDto);
        cartService.createCart(user);
    }
}
