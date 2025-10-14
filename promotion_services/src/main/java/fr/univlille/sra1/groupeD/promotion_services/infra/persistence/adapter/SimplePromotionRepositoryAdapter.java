package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.SimplePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.SimplePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.SimplePromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class SimplePromotionRepositoryAdapter implements SimplePromotionRepository {

    private SimplePromotionJpaRepository simplePromotionJpaRepository;

    @Autowired
    private SimplePromotionMapper mapper;

    public SimplePromotionRepositoryAdapter (SimplePromotionJpaRepository simplePromotionJpaRepository) {
        this.simplePromotionJpaRepository = simplePromotionJpaRepository;
    }


    @Override
    public Optional<SimplePromotion> findById(Long id) {
        return simplePromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<SimplePromotion> findByCode(Long code) {
        List<SimplePromotion> simplePromotions = this.findAll();
        return simplePromotions.stream().filter(simplePromotion -> simplePromotion.getCode().equals(code)).findFirst();
    }

    @Override
    public void deleteById(Long aLong) {

    }


    @Override
    public List<SimplePromotion> findAll() {
        return simplePromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public SimplePromotion save(SimplePromotion simplePromotion) {
        SimplePromotionEntity entity = mapper.toEntity(simplePromotion);
        SimplePromotionEntity savedEntity = simplePromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}
