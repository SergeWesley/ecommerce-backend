package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.UpdateStockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.DeleteLotCommand;
import fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.IdCommand;
import fr.univlille.sra1.groupeD.referencement_services.application.service.StockService;

@Component
public class StockCommandConsumer {

    private final StockService stockService;

    public StockCommandConsumer(StockService stockService) {
        this.stockService = stockService;
    }

    @KafkaListener(
            topics = "stock.update",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.UpdateStockRequest"
            }
    )
    public void onStockUpdate(UpdateStockRequest req) {
        stockService.updateStock(req);
    }

    @KafkaListener(
            topics = "stock.delete.byId",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.IdCommand"
            }
    )
    public void onStockDeleteById(IdCommand cmd) {
        stockService.removeStock(cmd.id());
    }

    @KafkaListener(
            topics = "stock.delete.byLot",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto.DeleteLotCommand"
            }
    )
    public void onStockDeleteByLot(DeleteLotCommand cmd) {
        stockService.removeStockByLot(cmd.lot());
    }

    @KafkaListener(
            topics = "stock.add",
            groupId = "referencement",
            properties = {
                "spring.json.value.default.type=fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest"
            }
    )
    public void onStockAdd(StockRequest req) {
        stockService.add(req);
    }
}
