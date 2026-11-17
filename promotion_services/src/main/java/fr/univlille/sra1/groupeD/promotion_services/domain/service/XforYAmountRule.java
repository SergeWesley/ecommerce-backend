package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;

/**
 * Règle pour la promotion "X produits pour un montant total de Y €" :
 * Le premier produit prend la valeur Y et les (X - 1) autres sont mis à 0 €.
 */
public class XforYAmountRule implements SpecialPromotionRule {

    private final XforYAmountPromotion promotion;

    public XforYAmountRule(XforYAmountPromotion promotion) {
        this.promotion = promotion;
    }

    @Override
    public boolean isApplicable(List<Product> remainingProducts) {
        return promotion != null && promotion.getY() != null && promotion.getX() != null
                && remainingProducts.size() >= promotion.getY();
    }

    @Override
    public void apply(List<Product> remainingProducts, List<Product> productsToPay) {
        int toRemove = Math.min(promotion.getX(), remainingProducts.size());
        Product first = remainingProducts.remove(0);
        first.setPrice(promotion.getY());
        productsToPay.add(first);
        for (int i = 1; i < toRemove; i++) {
            Product next = remainingProducts.remove(0);
            next.setPrice(0f);
            productsToPay.add(next);
        }
    }

    public XforYAmountPromotion getPromotion() {
        return promotion;
    }
}

