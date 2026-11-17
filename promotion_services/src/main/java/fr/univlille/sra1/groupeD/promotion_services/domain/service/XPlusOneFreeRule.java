package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;

/**
 * Règle pour la promotion "X achetés = 1 gratuit" :
 * Le produit le moins cher de la famille est offert (prix à 0), et les X autres restent payants.
 */
public class XPlusOneFreeRule implements SpecialPromotionRule {

    private final XPlusOneFreePromotion promotion;

    public XPlusOneFreeRule(XPlusOneFreePromotion promotion) {
        this.promotion = promotion;
    }

    @Override
    public boolean isApplicable(List<Product> remainingProducts) {
        return promotion != null && promotion.getX() != null && remainingProducts.size() > promotion.getX();
    }

    @Override
    public void apply(List<Product> remainingProducts, List<Product> productsToPay) {
        Product cheapestProduct = Collections.min(remainingProducts, Comparator.comparing(Product::getPrice));
        cheapestProduct.setPrice(0f);
        remainingProducts.remove(cheapestProduct);
        productsToPay.add(cheapestProduct);

        int toRemove = Math.min(promotion.getX(), remainingProducts.size());
        for (int i = 0; i < toRemove; i++) {
            productsToPay.add(remainingProducts.remove(0));
        }
    }

    public XPlusOneFreePromotion getPromotion() {
        return promotion;
    }
}

