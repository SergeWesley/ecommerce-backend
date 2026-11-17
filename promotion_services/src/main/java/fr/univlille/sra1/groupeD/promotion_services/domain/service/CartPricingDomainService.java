package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import java.util.ArrayList;
import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;

/**
 * Service de domaine responsable du calcul et de l'application des réductions de promotions.
 * Ne contient aucune dépendance technique (ni BDD, ni HTTP, ni Spring).
 * Respecte le principe OCP (Open/Closed Principle) : le calcul s'appuie sur des règles
 * extensibles (SpecialPromotionRule) sans avoir à modifier ce service.
 */
public class CartPricingDomainService {

    /**
     * Applique une liste de règles de promotions spéciales sur les produits d'une même famille.
     * Conforme OCP : fermé à la modification, ouvert à l'extension de nouvelles règles.
     *
     * @param products Liste des produits de la famille
     * @param rules Liste ordonnée des règles de promotions spéciales à appliquer
     * @return Liste des produits avec leurs prix finaux après application des réductions
     */
    public List<Product> applySpecialPromotionsToFamily(List<Product> products, List<SpecialPromotionRule> rules) {
        List<Product> remainingProducts = new ArrayList<>(products);
        List<Product> productsToPay = new ArrayList<>();

        if (rules != null) {
            for (SpecialPromotionRule rule : rules) {
                if (rule != null && rule.isApplicable(remainingProducts)) {
                    rule.apply(remainingProducts, productsToPay);
                }
            }
        }

        // Produits restants du groupe sans promotion appliquée
        productsToPay.addAll(remainingProducts);
        return productsToPay;
    }

    /**
     * Applique les promotions simples globales du panier sur le sous-total.
     *
     * @param subTotal Montant total avant remises globales panier
     * @param simplePromotions Liste des promotions simples appliquées au panier
     * @return Montant final après remises
     */
    public float applyCartPromotions(float subTotal, List<SimplePromotion> simplePromotions) {
        float total = subTotal;
        if (simplePromotions != null) {
            for (SimplePromotion promoOnCart : simplePromotions) {
                if (promoOnCart.getDiscountValue() != null) {
                    total -= promoOnCart.getDiscountValue().floatValue();
                } else if (promoOnCart.getDiscountPercentage() != null) {
                    int discountPercentage = promoOnCart.getDiscountPercentage().intValue();
                    total = total * (1 - (float) discountPercentage / 100);
                }
            }
        }
        return total;
    }
}
