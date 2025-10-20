package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XPlusOneFreePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.XPlusOneFreePromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.XPlusOneFreePromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.XPlusOneFreePromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class XPlusOneFreePromotionAdapter implements XPlusOneFreePromotionRepository {

    private XPlusOneFreePromotionJpaRepository xPlusOneFreePromotionJpaRepository;

    @Autowired
    private XPlusOneFreePromotionMapper mapper;

    public XPlusOneFreePromotionAdapter(XPlusOneFreePromotionJpaRepository xPlusOneFreePromotionJpaRepository) {
        this.xPlusOneFreePromotionJpaRepository = xPlusOneFreePromotionJpaRepository;
    }

    @Override
    public Optional<XPlusOneFreePromotion> findById(Long id) {
        return xPlusOneFreePromotionJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<XPlusOneFreePromotion> findByProductRef(String productRef) {
        return xPlusOneFreePromotionJpaRepository.findByProductRef(productRef) // la liste ne comporte qu'un seul element
                .stream()
                .findFirst()
                .map(mapper::toDomain);
    }

    @Override
    public List<XPlusOneFreePromotion> findAll() {
        return xPlusOneFreePromotionJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public XPlusOneFreePromotion save(XPlusOneFreePromotion xPlusOneFreePromotion) {
        XPlusOneFreePromotionEntity entity = mapper.toEntity(xPlusOneFreePromotion);
        XPlusOneFreePromotionEntity savedEntity = xPlusOneFreePromotionJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    
}
