package fr.univlille.sra1.groupeD.promotion_services;

import fr.univlille.sra1.groupeD.promotion_services.application.service.*;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import fr.univlille.sra1.groupeD.promotion_services.domain.service.CartPricingDomainService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CartServiceTest {

    @Mock private CartRepository cartRepository;
    @Mock private ProductServicePort productServicePort;
    @Mock private SimplePromotionRepository promotionRepository;
    @Mock private SimplePromotionService simplePromotionService;
    @Mock private XPlusOneFreePromotionService xPlusOneFreePromotionService;
    @Mock private XforYAmountPromotionService xforYAmountPromotionService;
    @Mock private SecondAtPercentagePromotionService secondAtPercentagePromotionService;
    @Spy private CartPricingDomainService cartPricingDomainService = new CartPricingDomainService();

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

    // ------------------------
    // Tests existants addItem
    // ------------------------
    @Test
    void addItem_shouldAddProductReferenceToCart_whenProductExists() {
        String productRef = "PROD-123";

        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(productServicePort.existsByReference(productRef)).thenReturn(true);
        when(cartRepository.save(any(Cart.class))).thenReturn(cart);

        cartService.addItem(productRef, 1L);

        verify(productServicePort).existsByReference(productRef);
        verify(cartRepository).save(cart);
        assertTrue(cart.getItems().contains(productRef));
    }

    @Test
    void addItem_shouldThrowException_whenCartNotFound() {
        when(cartRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                cartService.addItem("PROD-123", 99L)
        );

        assertEquals("Panier introuvable", ex.getMessage());
        verify(cartRepository, never()).save(any());
    }

    @Test
    void addItem_shouldThrowException_whenProductDoesNotExist() {
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));
        when(productServicePort.existsByReference("BAD-PROD")).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                cartService.addItem("BAD-PROD", 1L)
        );

        assertEquals("Produit introuvable", ex.getMessage());
        verify(cartRepository, never()).save(any());
    }

    // ------------------------
    // Tests getPrice
    // ------------------------
    @Test
    void getPrice_shouldReturnTotalPriceWithoutPromotions() {
        cart.getItems().add("PROD-ABC-001");
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        Product product = new Product();
        product.setReference("PROD-ABC-001");
        product.setPrice(100f);

        when(productServicePort.searchProductByRefOnly(anyList()))
                .thenReturn(List.of(product));

        // Pas de promotions actives
        when(xPlusOneFreePromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(xforYAmountPromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(secondAtPercentagePromotionService.findByProductRefActive(anyString())).thenReturn(null);

        float total = cartService.getPrice(1L);

        assertEquals(100f, total);
    }

    @Test
    void getPrice_shouldApplyFixedDiscountPromotionOnCart() {
        cart.getItems().add("PROD-XYZ-001");
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        Product product = new Product();
        product.setReference("PROD-XYZ-001");
        product.setPrice(100f);

        when(productServicePort.searchProductByRefOnly(anyList()))
                .thenReturn(List.of(product));

        when(xPlusOneFreePromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(xforYAmountPromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(secondAtPercentagePromotionService.findByProductRefActive(anyString())).thenReturn(null);

        SimplePromotion promo = new SimplePromotion();
        promo.setDiscountValue(BigDecimal.valueOf(10.0));
        cart.setSimplePromotions(new ArrayList<>(List.of(promo)));

        float total = cartService.getPrice(1L);

        assertEquals(90f, total);
    }

    @Test
    void getPrice_shouldApplyPercentageDiscountPromotionOnCart() {
        cart.getItems().add("PROD-XYZ-002");
        when(cartRepository.findById(1L)).thenReturn(Optional.of(cart));

        Product product = new Product();
        product.setReference("PROD-XYZ-002");
        product.setPrice(200f);

        when(productServicePort.searchProductByRefOnly(anyList()))
                .thenReturn(List.of(product));

        when(xPlusOneFreePromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(xforYAmountPromotionService.findByProductRefActive(anyString())).thenReturn(null);
        when(secondAtPercentagePromotionService.findByProductRefActive(anyString())).thenReturn(null);

        SimplePromotion promo = new SimplePromotion();
        promo.setDiscountPercentage(BigDecimal.valueOf(20.0));
        cart.setSimplePromotions(new ArrayList<>(List.of(promo)));

        float total = cartService.getPrice(1L);

        assertEquals(160f, total);
    }
}
