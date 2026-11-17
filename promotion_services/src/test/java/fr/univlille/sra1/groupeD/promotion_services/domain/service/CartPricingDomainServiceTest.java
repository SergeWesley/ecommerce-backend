package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;

public class CartPricingDomainServiceTest {

    private CartPricingDomainService pricingService;

    @BeforeEach
    void setUp() {
        pricingService = new CartPricingDomainService();
    }

    private Product createProduct(String ref, float price) {
        Product p = new Product();
        p.setReference(ref);
        p.setPrice(price);
        return p;
    }

    @Test
    void applySpecialPromotions_shouldMakeCheapestProductFree_whenXPlusOneFreeApplies() {
        Product p1 = createProduct("P1", 10f);
        Product p2 = createProduct("P2", 20f);
        Product p3 = createProduct("P3", 30f);

        // 2 achetés = 1 gratuit (donc pour 3 produits, le moins cher est gratuit)
        XPlusOneFreePromotion xPromo = XPlusOneFreePromotion.builder()
                .x(2)
                .build();

        List<Product> result = pricingService.applySpecialPromotionsToFamily(
                Arrays.asList(p1, p2, p3), List.of(new XPlusOneFreeRule(xPromo))
        );

        float total = (float) result.stream().mapToDouble(Product::getPrice).sum();
        // 20 + 30 = 50 (le produit à 10 est à 0)
        assertEquals(50f, total, 0.001);
    }

    @Test
    void applySpecialPromotions_shouldApplyPercentageOnSecondCheapest_whenSecondAtPercentageApplies() {
        Product p1 = createProduct("P1", 10f);
        Product p2 = createProduct("P2", 20f);

        // Le 2ème à -50% (sur le moins cher, donc p1 à 10 passe à 5)
        SecondAtPercentagePromotion secondPromo = SecondAtPercentagePromotion.builder()
                .percentageDiscount(BigDecimal.valueOf(50))
                .build();

        List<Product> result = pricingService.applySpecialPromotionsToFamily(
                Arrays.asList(p1, p2), List.of(new SecondAtPercentageRule(secondPromo))
        );

        float total = (float) result.stream().mapToDouble(Product::getPrice).sum();
        // 20 + 5 = 25
        assertEquals(25f, total, 0.001);
    }

    @Test
    void applySpecialPromotions_shouldApplyDiscountValueAndPercentage() {
        SimplePromotion fixedDiscount = new SimplePromotion();
        fixedDiscount.setDiscountValue(BigDecimal.valueOf(10));

        SimplePromotion percentageDiscount = new SimplePromotion();
        percentageDiscount.setDiscountPercentage(BigDecimal.valueOf(20));

        // Sous-total = 100
        // Moins 10€ = 90
        // Moins 20% = 72
        float result = pricingService.applyCartPromotions(100f, Arrays.asList(fixedDiscount, percentageDiscount));

        assertEquals(72f, result, 0.001);
    }

    @Test
    void applySpecialPromotions_withRuleList_shouldFollowOpenClosedPrinciple() {
        Product p1 = createProduct("P1", 10f);
        Product p2 = createProduct("P2", 20f);
        Product p3 = createProduct("P3", 30f);

        XPlusOneFreePromotion xPromo = XPlusOneFreePromotion.builder().x(2).build();
        List<SpecialPromotionRule> rules = List.of(new XPlusOneFreeRule(xPromo));

        List<Product> result = pricingService.applySpecialPromotionsToFamily(
                Arrays.asList(p1, p2, p3), rules
        );

        float total = (float) result.stream().mapToDouble(Product::getPrice).sum();
        assertEquals(50f, total, 0.001);
    }

    @Test
    void applySpecialPromotions_withCustomExtensionRule_shouldWorkWithoutModifyingDomainService() {
        // Démonstration OCP : une nouvelle règle (ex: "Le 3ème produit à 1€")
        // s'intègre directement sans modifier CartPricingDomainService
        SpecialPromotionRule thirdProductForOneEuroRule = new SpecialPromotionRule() {
            @Override
            public boolean isApplicable(List<Product> remainingProducts) {
                return remainingProducts.size() >= 3;
            }

            @Override
            public void apply(List<Product> remainingProducts, List<Product> productsToPay) {
                Product p1 = remainingProducts.remove(0);
                Product p2 = remainingProducts.remove(0);
                Product p3 = remainingProducts.remove(0);
                p3.setPrice(1f);
                productsToPay.addAll(List.of(p1, p2, p3));
            }
        };

        Product p1 = createProduct("P1", 10f);
        Product p2 = createProduct("P2", 20f);
        Product p3 = createProduct("P3", 30f);

        List<Product> result = pricingService.applySpecialPromotionsToFamily(
                Arrays.asList(p1, p2, p3), List.of(thirdProductForOneEuroRule)
        );

        float total = (float) result.stream().mapToDouble(Product::getPrice).sum();
        // 10 + 20 + 1 = 31€
        assertEquals(31f, total, 0.001);
    }
}
