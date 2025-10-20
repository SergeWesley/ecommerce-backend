package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;

public interface BulkPromotionRepository {
    /**
     * Recherche une promotion de lot par son identifiant.
     * @param id identifiant de la promotion
     * @return une Optional contenant la promotion si elle existe
     */
    Optional<BulkPromotion> findById(Long id);

    /**
     * Retourne toutes les promotions de lot.
     * @return liste des promotions de lot
     */
    List<BulkPromotion> findAll();

    /**
     * Sauvegarde une promotion de lot.
     * @param bulkPromotion la promotion à sauvegarder
     * @return la promotion sauvegardée
     */
    BulkPromotion save(BulkPromotion bulkPromotion);

    /**
     * Supprime une promotion de lot par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    void deleteById(Long id);

    /**
     * Retourne toutes les promotions de lot actives.
     * @return liste des promotions actives
     */
    List<BulkPromotion> findAllActive();
}
