package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.BulkPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.BulkPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.BulkPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.BulkPromotionMapper;

@Repository
public class BulkPromotionRepositoryAdapter implements BulkPromotionRepository {

    private BulkPromotionJpaRepository bulkPromotionJpaRepository;
    
    @Autowired
    private BulkPromotionMapper mapper;

    public BulkPromotionRepositoryAdapter(BulkPromotionJpaRepository bulkPromotionJpaRepository) {
        this.bulkPromotionJpaRepository = bulkPromotionJpaRepository;
    }

    @Override
    public Optional<BulkPromotion> findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<BulkPromotion> findAll() {
        return bulkPromotionJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    public BulkPromotion save(BulkPromotion bulkPromotion) {
        BulkPromotionEntity entity = mapper.toEntity(bulkPromotion);
        BulkPromotionEntity savedEntity = bulkPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<BulkPromotion> findAllActive() {
        return bulkPromotionJpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }
    
}
