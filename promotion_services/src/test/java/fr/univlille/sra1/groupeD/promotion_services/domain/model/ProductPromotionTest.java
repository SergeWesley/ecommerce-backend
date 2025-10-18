package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;

import org.junit.jupiter.api.Test;

public class ProductPromotionTest {

    @Test
    public void promotionShouldBeActiveWhenTodayIsWithinStartAndEndDates() {
        ProductPromotion promo = ProductPromotion.builder()
            .id(1L)
            .productRefs(Collections.singletonList("P123"))
            .startDate(LocalDate.now().minusDays(1))
            .endDate(LocalDate.now().plusDays(1))
            .discountPercentage(BigDecimal.valueOf(10))
            .discountValue(BigDecimal.ZERO)
            .products(Collections.emptyList())
            .build();

        assertTrue(promo.isActive(), "Promotion should be active when today is within the range");
    }

    public void promotionShouldBeInactiveWhenNowIsBeforeStartDate() {
        ProductPromotion promo = ProductPromotion.builder()
            .id(1L)
            .productRefs(Collections.singletonList("P123"))
            .startDate(LocalDate.now().plusDays(1))
            .endDate(LocalDate.now().plusDays(10))
            .discountPercentage(BigDecimal.valueOf(10))
            .discountValue(BigDecimal.valueOf(10))
            .products(Collections.emptyList())
            .build();

        assertFalse(promo.isActive(), "Promotion should not be active before the start date");
    }

    @Test
    public void promotionShouldBeInactiveWhenNowIsAfterEndDate() {
        ProductPromotion promo = ProductPromotion.builder()
            .id(1L)
            .productRefs(Collections.singletonList("P123"))
            .startDate(LocalDate.now().minusDays(10))
            .endDate(LocalDate.now().minusDays(1))
            .discountPercentage(BigDecimal.valueOf(10))
            .discountValue(BigDecimal.valueOf(10))
            .products(Collections.emptyList())
            .build();

        assertFalse(promo.isActive(), "Promotion should not be active after the end date");
    }

    @Test
    public void promotionShouldBeActiveOnStartDate() {
        ProductPromotion promo = ProductPromotion.builder()
            .id(1L)
            .productRefs(Collections.singletonList("P123"))
            .startDate(LocalDate.now())
            .endDate(LocalDate.now().plusDays(5))
            .discountPercentage(BigDecimal.valueOf(15))
            .discountValue(BigDecimal.ZERO)
            .products(Collections.emptyList())
            .build();

        assertTrue(promo.isActive(), "Promotion should be active on its end date");
    }

    @Test
    public void promotionShouldBeInactiveIfDatesAreNull() {
        ProductPromotion promo = ProductPromotion.builder()
            .id(1L)
            .productRefs(Collections.singletonList("P123"))
            .startDate(null)
            .endDate(null)
            .discountPercentage(BigDecimal.valueOf(20))
            .discountValue(BigDecimal.ZERO)
            .products(Collections.emptyList())
            .build();

        assertFalse(promo.isActive(), "Promotion should not be active if dates are null");
    }
}
