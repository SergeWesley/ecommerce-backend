package fr.univlille.sra1.groupeD.promotion_services.domain.port.external;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;

/**
 * Port d'accès aux services produits externes.
 * Définit les opérations disponibles pour interagir avec les produits.
 */
public interface ProductServicePort {

    /**
     * Vérifie si un produit existe pour une référence donnée.
     * 
     * @param productReference la référence du produit à vérifier
     * @return true si le produit existe, false sinon
     */
    boolean existsByReference(String productReference);

    /**
     * Récupère tous les produits liés à une promotion donnée.
     * 
     * @param promotionId l'identifiant de la promotion
     * @return liste des produits impactés par la promotion
     */
    List<Product> getProductsByPromotionId(Long promotionId);

    /**
     * Récupère les produits correspondant à des critères de sélection.
     *
     * @param categories liste des catégories (optionnel)
     * @param brands liste des marques (optionnel)
     * @param nearExpiration si vrai, inclut seulement les produits proches de leur date de péremption
     * @return liste des produits correspondant aux critères
     */
    List<Product> getProductsByCriteria(List<String> categories, List<String> brands, String reference, boolean nearExpiration);

    /**
     * Recherche les produits uniquement par leurs références.
     * @param refs liste des références produits
     * @return liste des produits trouvés
     */
    List<Product> searchProductByRefOnly(List<String> refs);
}
