package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.SecondAtPercentagePromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.SecondAtPercentagePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.application.service.XPlusOneFreePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SecondAtPercentagePromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;

@Component
public class AdvancedPromotionConsumer {

    @Autowired
    private SecondAtPercentagePromotionService secondAtPercentagePromotionService;

    @Autowired
    private XPlusOneFreePromotionService xPlusOneFreePromotionService;

    @Autowired
    private SecondAtPercentagePromotionDtoMapper secondAtPercentagePromotionDtoMapper;


    @KafkaListener(topics = "promotion.xPlusOneFree.create", groupId = "promotion-service", containerFactory = "xPlusOneFreePromotionKafkaListenerContainerFactory")
    public void consumeCreate(XPlusOneFreePromotion dto) {
        xPlusOneFreePromotionService.createXPlusOneFreePromotion(dto);
    } 

    @KafkaListener(topics = "promotion.xPlusOneFree.delete", groupId = "promotion-service", containerFactory = "promotionDeletedKafkaListenerContainerFactory")
    public void consumeDelete(PromotionDeletedEvent dto) {
        // xPlusOneFreePromotionService.deleteXPlusOneFreePromotion(dto.getPromotionId());
    } 

    @KafkaListener(topics = "promotion.secondAtPercentage.create", groupId = "promotion-service", containerFactory = "secondAtPercentagePromotionKafkaListenerContainerFactory")
    public void consumeCreate(SecondAtPercentagePromotionRequestDto dto) {
        SecondAtPercentagePromotion promotion = secondAtPercentagePromotionDtoMapper.toDomain(dto);
        secondAtPercentagePromotionService.createSecondAtPercentagePromotion(promotion);
    }
}
