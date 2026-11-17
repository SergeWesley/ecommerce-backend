package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.BulkPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.BulkPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.BulkPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.BulkPromotionMapper;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions en lot (BulkPromotion).
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class BulkPromotionRepositoryAdapter implements BulkPromotionRepository {

    private BulkPromotionJpaRepository bulkPromotionJpaRepository;
    
    @Autowired
    private BulkPromotionMapper mapper;

    public BulkPromotionRepositoryAdapter(BulkPromotionJpaRepository bulkPromotionJpaRepository) {
        this.bulkPromotionJpaRepository = bulkPromotionJpaRepository;
    }

    @Override
    /**
     * Recherche une promotion en lot par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<BulkPromotion> findById(Long id) {
        return bulkPromotionJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère toutes les promotions en lot.
     * @return liste des promotions en lot
     */
    public List<BulkPromotion> findAll() {
        return bulkPromotionJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    /**
     * Sauvegarde une promotion en lot.
     * @param bulkPromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public BulkPromotion save(BulkPromotion bulkPromotion) {
        BulkPromotionEntity entity = mapper.toEntity(bulkPromotion);
        BulkPromotionEntity savedEntity = bulkPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    /**
     * Supprime une promotion en lot par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    public void deleteById(Long id) {
        bulkPromotionJpaRepository.deleteById(id);
    }

    @Override
    /**
     * Récupère toutes les promotions en lot actives à la date courante.
     * @return liste des promotions en lot actives
     */
    public List<BulkPromotion> findAllActive() {
        return bulkPromotionJpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }
    
}
