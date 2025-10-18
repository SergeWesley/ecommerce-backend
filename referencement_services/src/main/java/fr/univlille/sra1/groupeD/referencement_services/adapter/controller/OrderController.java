package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderAdjustmentRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.application.service.OrderService;

@RestController
@RequestMapping("api/order")
public class OrderController {
	
	private OrderService os;
	
	public OrderController(OrderService os) {
		this.os = os;
	}
	
	@GetMapping("/{id}")
	public OrderResponse get(@PathVariable Long id) {
		return this.os.get(id);
	}
	
	@PostMapping("/add")
	public boolean add(@RequestBody OrderRequest orderRequest) {
		return this.os.add(orderRequest);
	}
	
//    @PostMapping("/place")
//    public ResponseEntity<Boolean> placeOrder(@RequestBody List<OrderLine> orderLines) {
//        boolean ok = os.validateAndApplyOrder(orderLines);
//        return ResponseEntity.status(ok ? HttpStatus.OK : HttpStatus.BAD_REQUEST).body(ok);
//    }
	
    @PatchMapping("/{orderID}/valid")
    public ResponseEntity<Boolean> validOrder(@PathVariable int orderID) {
        // Not implemented: requires order persistence
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(false);
    }

    @PostMapping("/adjust")
    public ResponseEntity<Void> adjustStocks(@RequestBody List<OrderAdjustmentRequest> adjustments) {
        os.processReturns(adjustments);
        return ResponseEntity.ok().build();
    }
	
}
