package fr.univlille.sra1.groupeD.promotion_services;


import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductServiceClient productService;

    @InjectMocks
    private CartService cartService;

    private Cart cart;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cart = new Cart();
        cart.setId(1L);
        cart.setItems(new ArrayList<>());
    }

    @Test
    void addItem_shouldAddProductReferenceToCart_whenProductExists() {
        // given
        String productRef = "PROD-123";
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(productService.existsByReference(productRef)).thenReturn(true);
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        // when
        cartService.addItem(productRef, 1L);

        // then
        ArgumentCaptor<Cart> cartCaptor = ArgumentCaptor.forClass(Cart.class);
        verify(cartRepository).save(cartCaptor.capture());

        Cart savedCart = cartCaptor.getValue();
        assertTrue(savedCart.getItems().contains(productRef));
        verify(productService, times(1)).existsByReference(productRef);
        verify(cartRepository, times(1)).save(any(Cart.class));
    }

    @Test
    void addItem_shouldThrowException_whenCartNotFound() {
        // given
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        // when + then
        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                cartService.addItem("PROD-123", 99L)
        );

        assertEquals("Panier introuvable", ex.getMessage());
        verify(cartRepository, never()).save(any());
    }

    @Test
    void addItem_shouldThrowException_whenProductDoesNotExist() {
        // given
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(productService.existsByReference("BAD-PROD")).thenReturn(false);

        // when + then
        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                cartService.addItem("BAD-PROD", 1L)
        );

        assertEquals("Produit introuvable", ex.getMessage());
        verify(cartRepository, never()).save(any());
    }
}
