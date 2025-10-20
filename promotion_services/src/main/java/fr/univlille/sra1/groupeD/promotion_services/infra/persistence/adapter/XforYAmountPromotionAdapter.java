package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.XforYAmountPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.XforYAmountPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.XforYAmountPromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class XforYAmountPromotionAdapter implements XforYAmountPromotionRepository {

    private XforYAmountPromotionJpaRepository xforYAmountPromotionJpaRepository;


    @Autowired
    XforYAmountPromotionMapper mapper;

    public XforYAmountPromotionAdapter(XforYAmountPromotionJpaRepository xforYAmountPromotionJpaRepository) {
        this.xforYAmountPromotionJpaRepository = xforYAmountPromotionJpaRepository;
    }

    @Override
    public Optional<XforYAmountPromotion> findById(Long id) {
        return xforYAmountPromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<XforYAmountPromotion> findByProductRef(String productRef) {
        return xforYAmountPromotionJpaRepository.findByProductRef(productRef) // la liste ne comporte qu'un seul element
                .stream()
                .findFirst()
                .map(mapper::toDomain);
    }

    @Override
    public List<XforYAmountPromotion> findAll() {
        return xforYAmountPromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public XforYAmountPromotion save(XforYAmountPromotion xforYAmountPromotion) {
        XforYAmountPromotionEntity entity = mapper.toEntity(xforYAmountPromotion);
        XforYAmountPromotionEntity savedEntity = xforYAmountPromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    
}
