package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.SimplePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.SimplePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.SimplePromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions simples.
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class SimplePromotionRepositoryAdapter implements SimplePromotionRepository {

    private SimplePromotionJpaRepository simplePromotionJpaRepository;

    @Autowired
    private SimplePromotionMapper mapper;

    public SimplePromotionRepositoryAdapter (SimplePromotionJpaRepository simplePromotionJpaRepository) {
        this.simplePromotionJpaRepository = simplePromotionJpaRepository;
    }

    @Override
    /**
     * Recherche une promotion simple par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<SimplePromotion> findById(Long id) {
        return simplePromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    /**
     * Recherche une promotion simple par son code.
     * @param code code de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<SimplePromotion> findByCode(Long code) {
        List<SimplePromotion> simplePromotions = this.findAll();
        return simplePromotions.stream().filter(simplePromotion -> simplePromotion.getCode().equals(code)).findFirst();
    }

    @Override
    /**
     * Suppression d'une promotion simple par son identifiant (non implémenté).
     * @param aLong identifiant de la promotion à supprimer
     */
    public void deleteById(Long aLong) {
        // Non implémenté
    }


    @Override
    /**
     * Récupère toutes les promotions simples.
     * @return liste des promotions simples
     */
    public List<SimplePromotion> findAll() {
        return simplePromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde une promotion simple.
     * @param simplePromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public SimplePromotion save(SimplePromotion simplePromotion) {
        SimplePromotionEntity entity = mapper.toEntity(simplePromotion);
        SimplePromotionEntity savedEntity = simplePromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}
