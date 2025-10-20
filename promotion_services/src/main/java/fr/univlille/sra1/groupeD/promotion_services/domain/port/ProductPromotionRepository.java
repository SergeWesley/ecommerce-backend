package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;

public interface ProductPromotionRepository {
    /**
     * Recherche une promotion produit par son identifiant.
     * @param id identifiant de la promotion
     * @return une Optional contenant la promotion si elle existe
     */
    Optional<ProductPromotion> findById(Long id);

    /**
     * Retourne toutes les promotions produits.
     * @return liste des promotions produits
     */
    List<ProductPromotion> findAll();

    /**
     * Sauvegarde une promotion produit.
     * @param productPromotion la promotion à sauvegarder
     * @return la promotion sauvegardée
     */
    ProductPromotion save(ProductPromotion productPromotion);

    /**
     * Supprime une promotion produit par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    void deleteById(Long id);

    /**
     * Retourne toutes les promotions produits actives.
     * @return liste des promotions actives
     */
    List<ProductPromotion> findAllActive();
}
