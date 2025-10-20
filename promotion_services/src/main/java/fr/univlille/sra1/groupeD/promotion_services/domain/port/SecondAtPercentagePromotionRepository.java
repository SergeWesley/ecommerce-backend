package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;

public interface SecondAtPercentagePromotionRepository {
    /**
     * Recherche une promotion "2ème à pourcentage" par son identifiant.
     * @param id identifiant de la promotion
     * @return une Optional contenant la promotion si elle existe
     */
    Optional<SecondAtPercentagePromotion> findById(Long id);

    /**
     * Retourne toutes les promotions "2ème à pourcentage".
     * @return liste des promotions
     */
    List<SecondAtPercentagePromotion> findAll();

    /**
     * Sauvegarde une promotion "2ème à pourcentage".
     * @param secondAtPercentagePromotion la promotion à sauvegarder
     * @return la promotion sauvegardée
     */
    SecondAtPercentagePromotion save(SecondAtPercentagePromotion secondAtPercentagePromotion);

    /**
     * Supprime une promotion "2ème à pourcentage" par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    void deleteById(Long id);

    /**
     * Retourne toutes les promotions "2ème à pourcentage" actives.
     * @return liste des promotions actives
     */
    List<SecondAtPercentagePromotion> findAllActive();

    Optional<SecondAtPercentagePromotion> findByProductRefActive(String productRef);
    
}
