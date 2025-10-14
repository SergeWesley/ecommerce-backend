package fr.univlille.sra1.groupeD.promotion_services.domain.port.external;


import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;

import java.util.List;
import java.util.Optional;

public interface SimpleMarketingOperation {
    Optional<MarketingOperation> findById(Long id);
    List<MarketingOperation> findAll();
    MarketingOperation save(MarketingOperation marketingOperation);
    void deleteById(Long id);
}
