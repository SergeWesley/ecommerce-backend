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
        ProductPromotion promo = new ProductPromotion(
            1L,
            Collections.singletonList("P123"),
            LocalDate.now().minusDays(1),
            LocalDate.now().plusDays(1),
            BigDecimal.valueOf(10),
            BigDecimal.valueOf(10),
            Collections.emptyList()
        );

        assertTrue(promo.isActive(), "Promotion should be active when today is within the range");
    }

    public void promotionShouldBeInactiveWhenNowIsBeforeStartDate() {
        ProductPromotion promo = new ProductPromotion(
            1L,
            Collections.singletonList("P123"),
            LocalDate.now().plusDays(1),
            LocalDate.now().plusDays(10),
            BigDecimal.valueOf(10),
            BigDecimal.valueOf(10),
            Collections.emptyList()
        );

        assertFalse(promo.isActive(), "Promotion should not be active before the start date");
    }

    @Test
    public void promotionShouldBeInactiveWhenNowIsAfterEndDate() {
        ProductPromotion promo = new ProductPromotion(
            1L,
            Collections.singletonList("P123"),
            LocalDate.now().minusDays(10),
            LocalDate.now().minusDays(1),
            BigDecimal.valueOf(10),
            BigDecimal.valueOf(10),
            Collections.emptyList()
        );
        
        assertFalse(promo.isActive(), "Promotion should not be active after the end date");
    }

    @Test
    public void promotionShouldBeActiveOnStartDate() {
        ProductPromotion promo = new ProductPromotion(
            1L,
            Collections.singletonList("P123"),
            LocalDate.now(),
            LocalDate.now().plusDays(5),
            BigDecimal.valueOf(15),
            BigDecimal.ZERO,
            Collections.emptyList()
        );

        assertTrue(promo.isActive(), "Promotion should be active on its end date");
    }

    @Test
    public void promotionShouldBeInactiveIfDatesAreNull() {
        ProductPromotion promo = new ProductPromotion(
            1L,
            Collections.singletonList("P123"),
            null,
            null,
            BigDecimal.valueOf(20),
            BigDecimal.ZERO,
            Collections.emptyList()
        );

        assertFalse(promo.isActive(), "Promotion should not be active if dates are null");
    }
}
