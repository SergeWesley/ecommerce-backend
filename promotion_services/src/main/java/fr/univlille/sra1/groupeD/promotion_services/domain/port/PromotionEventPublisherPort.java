package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;

public interface PromotionEventPublisherPort {
    void publishPromotionCreated(Promotion promotion);
    void publishPromotionDeleted(Promotion promotion);
}
