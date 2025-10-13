package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.consumer;

import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.PromotionCreatedEvent;
import fr.univlille.sra1.groupeD.referencement_services.application.service.ProductService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PromotionEventConsumer {

    private final ProductService productService;

    public PromotionEventConsumer(ProductService productService) {
        this.productService = productService;
    }

    @KafkaListener(topics = "promotion-created", groupId = "referencement")
    public void onPromotionCreated(PromotionCreatedEvent event) {
        productService.applyPromotion(//todo implement this method in ProductService
                event.produitId,
                event.reductionPourcentage,
                event.reductionValeur,
                event.dateDebut,
                event.dateFin
        );
    }
}
