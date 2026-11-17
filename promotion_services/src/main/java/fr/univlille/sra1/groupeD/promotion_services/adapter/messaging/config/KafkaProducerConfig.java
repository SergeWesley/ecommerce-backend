package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionCreatedEvent;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;

@Configuration
public class KafkaProducerConfig {

    @Bean
    public ProducerFactory<String, PromotionCreatedEvent> promotionCreatedProducerFactory() {
        Map<String, Object> props = commonProps();
        return new DefaultKafkaProducerFactory<>(props);
    }

    @Bean
    public KafkaTemplate<String, PromotionCreatedEvent> kafkaTemplateCreated() {
        return new KafkaTemplate<>(promotionCreatedProducerFactory());
    }

    @Bean
    public ProducerFactory<String, PromotionDeletedEvent> promotionDeletedProducerFactory() {
        Map<String, Object> props = commonProps();
        return new DefaultKafkaProducerFactory<>(props);
    }

    @Bean
    public KafkaTemplate<String, PromotionDeletedEvent> kafkaTemplateDeleted() {
        return new KafkaTemplate<>(promotionDeletedProducerFactory());
    }

    private Map<String, Object> commonProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, true);
        
        // Use short aliases instead of full class names to decouple services
        props.put(JsonSerializer.TYPE_MAPPINGS, 
            "PromotionCreatedEvent:fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionCreatedEvent," +
            "PromotionDeletedEvent:fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent"
        );
        
        return props;
    }
}
