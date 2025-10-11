package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;

public interface PromotionEventPublisherPort {
    void publishPromotionCreated(ProductPromotion promotion);
}
