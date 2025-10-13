package fr.univlille.sra1.groupeD.promotion_services.domain.port.external;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;

public interface ProductServicePort {

    /**
     * Vérifie si un produit existe pour une référence donnée.
     * 
     * @param productReference la référence du produit à vérifier
     * @return true si le produit existe, false sinon
     */
    boolean existsByReference(Long productReference);

    /**
     * Récupère tous les produits liés à une promotion donnée.
     * 
     * @param promotionId l'identifiant de la promotion
     * @return liste des produits impactés par la promotion
     */
    List<Product> getProductsByPromotionId(Long promotionId);
}
