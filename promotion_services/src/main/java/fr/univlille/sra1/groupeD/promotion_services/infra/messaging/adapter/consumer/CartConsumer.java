package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.adapter.consumer;

import fr.univlille.sra1.groupeD.promotion_services.application.service.UserService;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.CartDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.CartRequestDto;

@Component
public class CartConsumer {

    @Autowired
    private UserService userService;

    private final CartService cartService;
    private final CartDtoMapper mapper;

    public CartConsumer(
        CartService cartService,
        CartDtoMapper mapper
    ) {
        this.cartService = cartService;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "cart.create", groupId = "cart-service", containerFactory = "cartKafkaListenerContainerFactory")
    public void consumeCreate(CartRequestDto cartRequestDto) {
        Cart cart = mapper.toDomain(cartRequestDto);
        if(!(this.userService.userExists(cart.getUser().getId()))) throw new ResourceNotFoundException("User with id " + cart.getUser().getId() + " does not exist.");

        cartService.createCart(cart);
    }
}
