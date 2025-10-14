package fr.univlille.sra1.groupeD.promotion_services;

import fr.univlille.sra1.groupeD.promotion_services.application.service.CartService;
import fr.univlille.sra1.groupeD.promotion_services.application.service.SimplePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Cart;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.CartRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class PromotionServiceTest {

    private final SimplePromotionService simplePromotionService = mock(SimplePromotionService.class);
    private final CartRepository cartRepository = mock(CartRepository.class);
    private final SimplePromotionRepository promotionRepository = mock(SimplePromotionRepository.class);
    private final SimplePromotionService promotionService = mock(SimplePromotionService.class);
    private final CartService  cartService = new CartService();

    @Test
    void testAddPromoOnCart_withPercentageReduction() {
        // given
        SimplePromotion promo = new SimplePromotion();
        promo.setPercentage(15);
        promo.setValueToReduce(null);

        Cart cart = new Cart();
        cart.setId(1L);
        cart.setAmountAfterDiscount(new BigDecimal("100.00"));

        when(simplePromotionService.findByCode(123L)).thenReturn(promo);
        when(cartRepository.findById(1L)).thenReturn(java.util.Optional.of(cart));

        // when
        cartService.addPromoOnCart(1L, 123L);

        // then
        assertThat(cart.getAmountAfterDiscount()).isEqualByComparingTo("85.00"); // 100 - 15%
        verify(cartRepository).save(cart);
        verify(promotionRepository).save(promo);
    }

    @Test
    void testAddPromoOnCart_withFixedValueReduction() {
        // given
        SimplePromotion promo = new SimplePromotion();
        promo.setPercentage(null);
        promo.setValueToReduce(20);

        Cart cart = new Cart();
        cart.setId(1L);
        cart.setAmountAfterDiscount(new BigDecimal("100.00"));

        when(simplePromotionService.findByCode(123L)).thenReturn(promo);
        when(cartRepository.findById(1L)).thenReturn(java.util.Optional.of(cart));

        // when
        cartService.addPromoOnCart(1L, 123L);

        // then
        assertThat(cart.getAmountAfterDiscount()).isEqualByComparingTo("80.00"); // 100 - 20
    }
}
