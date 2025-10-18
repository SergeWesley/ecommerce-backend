package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.PromotionCreatedEvent;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.PromotionDeletedEvent;
import fr.univlille.sra1.groupeD.referencement_services.application.service.ProductService;

@Component
public class PromotionEventConsumer {

    private final ProductService productService;

    public PromotionEventConsumer(ProductService productService) {
        this.productService = productService;
    }

    @KafkaListener(topics = "promotion-created", groupId = "referencement")
    public void onPromotionCreated(PromotionCreatedEvent event) {
        if (event.getProductRefs() == null) {
            return;
        }
        for (String ref : event.getProductRefs()) {
            productService.applyPromotionByReference(
                ref,
                event.getPromotionId(),
                event.getDiscountPercentage(),
                event.getDiscountValue(),
                event.getEndDate(),
                event.getStartDate()
            );
        }
    }

    @KafkaListener(topics = "promotion-deleted", groupId = "referencement")
    public void onPromotionDeleted(PromotionDeletedEvent event) {
        productService.removePromotionByPromotionId(event.getPromotionId());
    }
}
