package fr.univlille.sra1.groupeD.promotion_services;


import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.CartItem;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductPromotionService productService;

    @InjectMocks
    private CartService cartService;

    private Cart cart;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cart = new Cart();
        cart.setId(Long.valueOf(1L));
        cart.setItems(new LinkedHashSet<>());
    }

    @Test
    void addItem_shouldAddNewProductToCart() {
        // Given
        Long idProduct = (Long) 10L;
        Long idCart = (Long) 1L;
        int quantity = 2;

        when(cartRepository.findById(idCart)).thenReturn(Optional.of(cart));

        // promotions simulées
        ProductPromotion promo1 = new ProductPromotion();
        promo1.setReductionValeur(BigDecimal.valueOf(5));

        ProductPromotion promo2 = new ProductPromotion();
        promo2.setReductionValeur(BigDecimal.valueOf(3));

        when(productService.getAllProductPromotionsByReference(idProduct))
                .thenReturn(new LinkedList<>(List.of(promo1, promo2)));

        // When
        cartService.addItem(idProduct, idCart, quantity);

        // Then
        verify(cartRepository).save(cart);
        assertThat(cart.getItems()).hasSize(1);
        CartItem item = cart.getItems().stream().findFirst().orElseThrow();
        assertThat(item.getProductId()).isEqualTo(idProduct);
        assertThat(item.getQuantite()).isEqualTo(quantity);
        assertThat(item.getAppliedDiscount()).isEqualByComparingTo(BigDecimal.valueOf(8)); // 5 + 3
    }

    @Test
    void addItem_shouldIncreaseQuantityWhenProductAlreadyExists() {
        // Given
        Long idProduct = (Long) 20L;
        Long idCart = (Long) 1L;
        int existingQty = 1;
        int additionalQty = 2;

        CartItem existingItem = new CartItem();
        existingItem.setProductId(idProduct);
        existingItem.setQuantite(Integer.valueOf(existingQty));
        existingItem.setAppliedDiscount(BigDecimal.valueOf(2));
        cart.getItems().add(existingItem);

        when(cartRepository.findById(idCart)).thenReturn(Optional.of(cart));

        ProductPromotion promo1 = new ProductPromotion();
        promo1.setReductionValeur(BigDecimal.valueOf(1));

        ProductPromotion promo2 = new ProductPromotion();
        promo2.setReductionValeur(BigDecimal.valueOf(1));

        when(productService.getAllProductPromotionsByReference(idProduct))
                .thenReturn(new LinkedList<>(List.of(promo1, promo2)));

        // When
        cartService.addItem(idProduct, idCart, additionalQty);

        // Then
        verify(cartRepository).save(cart);
        assertThat(cart.getItems()).hasSize(1);
        CartItem item = cart.getItems().stream().findFirst().orElseThrow();
        assertThat(item.getQuantite()).isEqualTo(existingQty + additionalQty);
        // 2 (ancien) + 1 + 1 (nouvelles réductions)
        assertThat(item.getAppliedDiscount()).isEqualByComparingTo(BigDecimal.valueOf(4));
    }

    @Test
    void addItem_shouldThrowIfCartNotFound() {
        // Given
        when(cartRepository.findById(Long.valueOf(999L))).thenReturn(Optional.empty());

        // Then
        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class,
                () -> cartService.addItem((Long) 1L, (Long)999L, 1));
    }
}
