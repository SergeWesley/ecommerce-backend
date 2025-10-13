package fr.univlille.sra1.groupeD.promotion_services.domain.port.external;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;

import java.util.List;

public interface ProductServicePort {

    /**
     * Vérifie si un produit existe pour une référence donnée.
     * 
     * @param productReference la référence du produit à vérifier
     * @return true si le produit existe, false sinon
     */
    boolean existsByReference(Long productReference);

    List<ProductPromotion> getByReference(Long productReference);
}
