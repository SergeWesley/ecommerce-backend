package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;

public interface MarketingOperationService {
    void addPromotion(MarketingOperation promotion);
    void removePromotion(Integer idPromotion);
    void newCustomer(Integer idCustomer, Integer idPromotion);
}
