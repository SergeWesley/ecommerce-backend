package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromtotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.ProductPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.ProductPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.ProductPromotionMapper;

@Repository
public class ProductPromotionRepositoryAdapter implements ProductPromtotionRepository {

    private ProductPromotionJpaRepository productPromotionJpaRepository;
    
    @Autowired
    private ProductPromotionMapper mapper;

    public ProductPromotionRepositoryAdapter(ProductPromotionJpaRepository productPromotionJpaRepository) {
        this.productPromotionJpaRepository = productPromotionJpaRepository;
    }

    @Override
    public Optional<ProductPromotion> findById(Long id) {
        return productPromotionJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<ProductPromotion> findAll() {
        return productPromotionJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public ProductPromotion save(ProductPromotion productPromotion) {
        ProductPromotionEntity entity = mapper.toEntity(productPromotion);
        ProductPromotionEntity savedEntity = productPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        productPromotionJpaRepository.deleteById(id);
    }

    @Override
    public List<ProductPromotion> findAllActive() {
        return productPromotionJpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }    
}
