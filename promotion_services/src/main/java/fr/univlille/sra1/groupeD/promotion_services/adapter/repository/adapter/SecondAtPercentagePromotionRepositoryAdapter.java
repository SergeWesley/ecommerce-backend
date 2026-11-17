package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.SecondAtPercentagePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.SecondAtPercentagePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.SecondAtPercentagePromotionMapper;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions "2ème à pourcentage".
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class SecondAtPercentagePromotionRepositoryAdapter implements SecondAtPercentagePromotionRepository {

    @Autowired
    private SecondAtPercentagePromotionMapper mapper;

    private SecondAtPercentagePromotionJpaRepository jpaRepository;

    public SecondAtPercentagePromotionRepositoryAdapter(SecondAtPercentagePromotionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    /**
     * Recherche une promotion "2ème à pourcentage" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<SecondAtPercentagePromotion> findById(Long id) {
        return jpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère toutes les promotions "2ème à pourcentage".
     * @return liste des promotions
     */
    public List<SecondAtPercentagePromotion> findAll() {
        return jpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    /**
     * Sauvegarde une promotion "2ème à pourcentage".
     * @param secondAtPercentagePromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public SecondAtPercentagePromotion save(SecondAtPercentagePromotion secondAtPercentagePromotion) {
        SecondAtPercentagePromotionEntity entity = mapper.toEntity(secondAtPercentagePromotion);
        SecondAtPercentagePromotionEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    /**
     * Récupère toutes les promotions "2ème à pourcentage" actives à la date courante.
     * @return liste des promotions actives
     */
    public List<SecondAtPercentagePromotion> findAllActive() {
        return jpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    /**
     * Recherche une promotion "2ème à pourcentage" active par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou vide si aucune active
     */
    public Optional<SecondAtPercentagePromotion> findByProductRefActive(String productRef) {
        return jpaRepository.findByProductRefActive(productRef)
            .stream()
            .findFirst()
            .map(mapper::toDomain);
    }
}
