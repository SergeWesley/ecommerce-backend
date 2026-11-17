package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.BulkPromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.CartRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.ProductPromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SecondAtPercentagePromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SimplePromotionDto;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;

@Configuration
@EnableKafka
public class KafkaConsumerConfig {

    @Bean
    public ConsumerFactory<String, ProductPromotionRequestDto> productConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.application.dto.request.ProductPromotionRequestDto");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(ProductPromotionRequestDto.class, false)));
    }

    @Bean
    public ConsumerFactory<String, BulkPromotionRequestDto> bulkConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.application.dto.request.BulkPromotionRequestDto");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(BulkPromotionRequestDto.class, false)));
    }

    @Bean
    public ConsumerFactory<String, CartRequestDto> cartConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.application.dto.request.CartRequestDto");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(CartRequestDto.class, false)));
    }

    @Bean
    public ConsumerFactory<String, SimplePromotionDto> simplePromotionConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SimplePromotionDto");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(SimplePromotionDto.class, false)));
    }

    @Bean
    public ConsumerFactory<String, XPlusOneFreePromotion> xPlusOneFreePromotionConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(XPlusOneFreePromotion.class, false)));
    }

    @Bean
    public ConsumerFactory<String, SecondAtPercentagePromotionRequestDto> secondAtPercentagePromotionConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SecondAtPercentagePromotionRequestDto");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(SecondAtPercentagePromotionRequestDto.class, false)));
    }

    @Bean
    public ConsumerFactory<String, PromotionDeletedEvent> promotionDeletedConsumerFactory() {
        Map<String, Object> props = commonProps();
        props.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent");
        return new DefaultKafkaConsumerFactory<>(props,
            new StringDeserializer(),
            new ErrorHandlingDeserializer<>(new JsonDeserializer<>(PromotionDeletedEvent.class, false)));
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProductPromotionRequestDto> productKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProductPromotionRequestDto> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(productConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, BulkPromotionRequestDto> bulkKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, BulkPromotionRequestDto> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(bulkConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, CartRequestDto> cartKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, CartRequestDto> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(cartConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, SimplePromotionDto> simplePromotionKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, SimplePromotionDto> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(simplePromotionConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, XPlusOneFreePromotion> xPlusOneFreePromotionKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, XPlusOneFreePromotion> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(xPlusOneFreePromotionConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, SecondAtPercentagePromotionRequestDto> secondAtPercentagePromotionKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, SecondAtPercentagePromotionRequestDto> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(secondAtPercentagePromotionConsumerFactory());
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, PromotionDeletedEvent> promotionDeletedKafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, PromotionDeletedEvent> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(promotionDeletedConsumerFactory());
        return factory;
    }

    private Map<String, Object> commonProps() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "promotion-service");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        props.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        return props;
    }
}
