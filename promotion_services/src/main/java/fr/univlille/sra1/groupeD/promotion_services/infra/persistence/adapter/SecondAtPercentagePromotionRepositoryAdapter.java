package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.SecondAtPercentagePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.SecondAtPercentagePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.SecondAtPercentagePromotionMapper;

@Repository
public class SecondAtPercentagePromotionRepositoryAdapter implements SecondAtPercentagePromotionRepository {

    @Autowired
    private SecondAtPercentagePromotionMapper mapper;

    private SecondAtPercentagePromotionJpaRepository jpaRepository;

    public SecondAtPercentagePromotionRepositoryAdapter(SecondAtPercentagePromotionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<SecondAtPercentagePromotion> findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public List<SecondAtPercentagePromotion> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public SecondAtPercentagePromotion save(SecondAtPercentagePromotion secondAtPercentagePromotion) {
        SecondAtPercentagePromotionEntity entity = mapper.toEntity(secondAtPercentagePromotion);
        SecondAtPercentagePromotionEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<SecondAtPercentagePromotion> findAllActive() {
        return jpaRepository.findActivePromotions(LocalDate.now()).stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    public Optional<SecondAtPercentagePromotion> findByProductRefActive(String productRef) {
        return jpaRepository.findByProductRefActive(productRef)
            .stream()
            .findFirst()
            .map(mapper::toDomain);
    }
}
