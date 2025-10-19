package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.consumer;

import static java.lang.Math.log;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.IdCommand;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.ModifyProductCommand;
import fr.univlille.sra1.groupeD.referencement_services.application.service.ProductService;
import lombok.extern.slf4j.Slf4j; 

@Slf4j
@Component
public class ProductCommandConsumer {

    private final ProductService productService;

    public ProductCommandConsumer(ProductService productService) {
        this.productService = productService;
    }

@KafkaListener(
  topics = "product.add",
  groupId = "referencement",
  properties = {
    "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.ProductRequest"
  }
)
public void onProductAdd(ProductRequest req) {
    log.info("Received product.add event: {}", req);
    productService.addProduct(req);
}

    @KafkaListener(
            topics = "product.modify",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.ModifyProductCommand"
            }
    )
    public void onProductModify(ModifyProductCommand cmd) {
        productService.modifyProduct(cmd.id(), cmd.body());
    }

    @KafkaListener(
            topics = "product.delete",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.IdCommand"
            }
    )
    public void onProductDelete(IdCommand cmd) {
        productService.deleteProduct(cmd.id());
    }
}
