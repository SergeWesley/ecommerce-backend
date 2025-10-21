package fr.univlille.sra1.groupeD.promotion_services.domain.port;


import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;

import java.util.List;
import java.util.Optional;

public interface XPlusOneFreePromotionRepository {
    /**
     * Recherche une promotion "X+1 offert" par son identifiant.
     * @param id identifiant de la promotion
     * @return une Optional contenant la promotion si elle existe
     */
    Optional<XPlusOneFreePromotion> findById(Long id);

    /**
     * Recherche une promotion "X+1 offert" par référence produit.
     * @param productRef référence du produit
     * @return une Optional contenant la promotion si elle existe
     */
    Optional<XPlusOneFreePromotion> findByProductRefActive(String productRef);

    /**
     * Retourne toutes les promotions "X+1 offert".
     * @return liste des promotions
     */
    List<XPlusOneFreePromotion> findAll();

    /**
     * Sauvegarde une promotion "X+1 offert".
     * @param xPlusOneFreePromotion la promotion à sauvegarder
     * @return la promotion sauvegardée
     */
    XPlusOneFreePromotion save(XPlusOneFreePromotion xPlusOneFreePromotion);
}
