package fr.univlille.sra1.groupeD.promotion_services.domain.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;

/**
 * Stratégie d'application d'une promotion spéciale sur un panier.
 * Respecte le principe Open/Closed (OCP) de SOLID : l'ajout d'une nouvelle règle de promotion
 * se fait par création d'une nouvelle classe implémentant cette interface, sans modifier le service de calcul.
 */
public interface SpecialPromotionRule {

    /**
     * Vérifie si la règle est applicable sur la liste des produits restants de la famille.
     *
     * @param remainingProducts Produits restants non encore traités
     * @return true si la règle peut s'appliquer, false sinon
     */
    boolean isApplicable(List<Product> remainingProducts);

    /**
     * Applique la promotion : calcule les réductions, retire les produits traités de
     * remainingProducts et les ajoute à productsToPay.
     *
     * @param remainingProducts Produits disponibles
     * @param productsToPay Produits traités avec leur prix final
     */
    void apply(List<Product> remainingProducts, List<Product> productsToPay);
}

