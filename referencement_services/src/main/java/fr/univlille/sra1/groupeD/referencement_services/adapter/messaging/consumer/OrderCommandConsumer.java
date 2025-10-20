package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.RefusedProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.OrderIdCommand;
import fr.univlille.sra1.groupeD.referencement_services.application.service.OrderService;

@Component
public class OrderCommandConsumer {

  private final OrderService orderService;

  public OrderCommandConsumer(OrderService orderService) { this.orderService = orderService; }

  @KafkaListener(
      topics = "order.add",
      groupId = "referencement",
      properties = {
        "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest"
      }
  )
  public void onOrderAdd(OrderRequest req) {
    orderService.add(req);
  }

  @KafkaListener(
      topics = "order.valid",
      groupId = "referencement",
      properties = {
        "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.OrderIdCommand"
      }
  )
  public void onOrderValid(OrderIdCommand cmd) {
    orderService.validOrder(cmd.orderID());
  }

  @KafkaListener(
      topics = "order.refuse",
      groupId = "referencement",
      properties = {
        "spring.json.value.default.type=java.util.ArrayList"
      }
  )
  public void onOrderRefuse(java.util.List<RefusedProductRequest> refused) {
    orderService.processReturns(refused);
  }
}
