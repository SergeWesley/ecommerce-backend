package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XPlusOneFreePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.XPlusOneFreePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.XPlusOneFreePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.XPlusOneFreePromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions "X+1 gratuit".
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class XPlusOneFreePromotionAdapter implements XPlusOneFreePromotionRepository {

    private XPlusOneFreePromotionJpaRepository xPlusOneFreePromotionJpaRepository;

    @Autowired
    private XPlusOneFreePromotionMapper mapper;

    public XPlusOneFreePromotionAdapter(XPlusOneFreePromotionJpaRepository xPlusOneFreePromotionJpaRepository) {
        this.xPlusOneFreePromotionJpaRepository = xPlusOneFreePromotionJpaRepository;
    }

    @Override
    /**
     * Recherche une promotion "X+1 gratuit" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<XPlusOneFreePromotion> findById(Long id) {
        return xPlusOneFreePromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    /**
     * Recherche une promotion "X+1 gratuit" active par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou vide si aucune active
     */
    public Optional<XPlusOneFreePromotion> findByProductRefActive(String productRef) {
        return xPlusOneFreePromotionJpaRepository.findByProductRefActive(productRef) // la liste ne comporte qu'un seul element
            .stream()
            .findFirst()
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère toutes les promotions "X+1 gratuit".
     * @return liste des promotions
     */
    public List<XPlusOneFreePromotion> findAll() {
        return xPlusOneFreePromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde une promotion "X+1 gratuit".
     * @param xPlusOneFreePromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public XPlusOneFreePromotion save(XPlusOneFreePromotion xPlusOneFreePromotion) {
        XPlusOneFreePromotionEntity entity = mapper.toEntity(xPlusOneFreePromotion);
        XPlusOneFreePromotionEntity savedEntity = xPlusOneFreePromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }   
}
