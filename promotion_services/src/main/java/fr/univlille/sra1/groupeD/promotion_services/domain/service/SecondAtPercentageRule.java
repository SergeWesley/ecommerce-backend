package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;

/**
 * Règle pour la promotion "Le 2ème à -X%" :
 * Le produit le moins cher bénéficie de la réduction en pourcentage,
 * et le plus cher reste au prix fort.
 */
public class SecondAtPercentageRule implements SpecialPromotionRule {

    private final SecondAtPercentagePromotion promotion;

    public SecondAtPercentageRule(SecondAtPercentagePromotion promotion) {
        this.promotion = promotion;
    }

    @Override
    public boolean isApplicable(List<Product> remainingProducts) {
        return promotion != null && promotion.getPercentageDiscount() != null && remainingProducts.size() >= 2;
    }

    @Override
    public void apply(List<Product> remainingProducts, List<Product> productsToPay) {
        Product cheapestProduct = Collections.min(remainingProducts, Comparator.comparing(Product::getPrice));
        float discountedPrice = cheapestProduct.getPrice() * (1 - promotion.getPercentageDiscount().floatValue() / 100);
        cheapestProduct.setPrice(discountedPrice);
        productsToPay.add(cheapestProduct);
        remainingProducts.remove(cheapestProduct);

        // Le suivant reste à plein prix
        if (!remainingProducts.isEmpty()) {
            productsToPay.add(remainingProducts.remove(0));
        }
    }

    public SecondAtPercentagePromotion getPromotion() {
        return promotion;
    }
}

