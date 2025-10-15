package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.adapter;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.AdvancedPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.jpa.AdvancedPromotionJpaRepository;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.AdvancedPromotionMapper;

@Repository
public class AdvancedPromotionRepositoryAdapter implements AdvancedPromotionRepository {

    private AdvancedPromotionJpaRepository advancedPromotionJpaRepository;

    @Autowired
    private AdvancedPromotionMapper mapper;

    public AdvancedPromotionRepositoryAdapter(AdvancedPromotionJpaRepository advancedPromotionJpaRepository) {
        this.advancedPromotionJpaRepository = advancedPromotionJpaRepository;
    }

    @Override
    public Optional<AdvancedPromotion> findById(Long id) {
        return this.advancedPromotionJpaRepository.findById(id)
            .map(mapper::toDomain);
    }

    @Override
    public List<AdvancedPromotion> findAll() {
        return this.advancedPromotionJpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public List<AdvancedPromotion> findAllActive() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllActive'");
    }
    
}
