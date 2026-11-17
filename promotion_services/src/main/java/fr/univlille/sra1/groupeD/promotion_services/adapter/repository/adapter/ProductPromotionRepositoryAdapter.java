package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.ProductPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.jpa.ProductPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper.ProductPromotionMapper;

@Repository
/**
 * Adaptateur du repository pour la gestion des promotions produit (ProductPromotion).
 * Permet de faire le lien entre la couche JPA et le domaine.
 */
public class ProductPromotionRepositoryAdapter implements ProductPromotionRepository {

    private ProductPromotionJpaRepository productPromotionJpaRepository;
    
    @Autowired
    private ProductPromotionMapper mapper;

    public ProductPromotionRepositoryAdapter(ProductPromotionJpaRepository productPromotionJpaRepository) {
        this.productPromotionJpaRepository = productPromotionJpaRepository;
    }

    @Override
    /**
     * Recherche une promotion produit par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou vide si non trouvée
     */
    public Optional<ProductPromotion> findById(Long id) {
        return productPromotionJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    /**
     * Récupère toutes les promotions produit.
     * @return liste des promotions produit
     */
    public List<ProductPromotion> findAll() {
        return productPromotionJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    /**
     * Sauvegarde une promotion produit.
     * @param productPromotion promotion à sauvegarder
     * @return promotion sauvegardée
     */
    public ProductPromotion save(ProductPromotion productPromotion) {
        ProductPromotionEntity entity = mapper.toEntity(productPromotion);
        ProductPromotionEntity savedEntity = productPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    /**
     * Supprime une promotion produit par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    public void deleteById(Long id) {
        productPromotionJpaRepository.deleteById(id);
    }

    @Override
    /**
     * Récupère toutes les promotions produit actives à la date courante.
     * @return liste des promotions produit actives
     */
    public List<ProductPromotion> findAllActive() {
        return productPromotionJpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }
}
