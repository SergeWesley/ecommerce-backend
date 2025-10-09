package fr.univlille.sra1.groupeD.promotion_services.application.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.application.service.MarketingOperationService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MarketingOperationServiceImpl implements MarketingOperationService {

    private static final Logger log = LoggerFactory.getLogger(MarketingOperationServiceImpl.class);
    private final AtomicInteger counter = new AtomicInteger();

    @Override
    public void addPromotion(MarketingOperation promotion) {
        log.info("addPromotion called (id={}) with {}", counter.incrementAndGet(), promotion);
        // TODO: persist promotion via repository when available
    }

    @Override
    public void removePromotion(Integer idPromotion) {
        log.info("removePromotion called for id={}", idPromotion);
        // TODO: remove promotion via repository when available
    }

    @Override
    public void newCustomer(Integer idCustomer, Integer idPromotion) {
        log.info("newCustomer called: customer={}, promotion={}", idCustomer, idPromotion);
        // TODO: implement business logic
    }
}
