package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.XforYAmountPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.XforYAmountPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.XforYAmountPromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions "X pour Y montant".
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class XforYAmountPromotionAdapter implements XforYAmountPromotionRepository {

    private XforYAmountPromotionJpaRepository xforYAmountPromotionJpaRepository;

    @Autowired
    XforYAmountPromotionMapper mapper;

    public XforYAmountPromotionAdapter(XforYAmountPromotionJpaRepository xforYAmountPromotionJpaRepository) {
        this.xforYAmountPromotionJpaRepository = xforYAmountPromotionJpaRepository;
    }

    @Override
    /**
     * Recherche une promotion "X pour Y montant" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<XforYAmountPromotion> findById(Long id) {
        return xforYAmountPromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    /**
     * Recherche une promotion "X pour Y montant" active par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou vide si aucune active
     */
    public Optional<XforYAmountPromotion> findByProductRefActive(String productRef) {
        return xforYAmountPromotionJpaRepository.findByProductRefActive(productRef) // la liste ne comporte qu'un seul element
            .stream()
            .findFirst()
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère toutes les promotions "X pour Y montant".
     * @return liste des promotions
     */
    public List<XforYAmountPromotion> findAll() {
        return xforYAmountPromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde une promotion "X pour Y montant".
     * @param xforYAmountPromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public XforYAmountPromotion save(XforYAmountPromotion xforYAmountPromotion) {
        XforYAmountPromotionEntity entity = mapper.toEntity(xforYAmountPromotion);
        XforYAmountPromotionEntity savedEntity = xforYAmountPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}
