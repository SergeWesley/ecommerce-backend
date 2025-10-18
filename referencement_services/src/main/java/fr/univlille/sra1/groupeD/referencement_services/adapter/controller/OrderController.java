package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.RefusedProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.RefusedProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.application.service.OrderService;

@RestController
@RequestMapping("api/order")
public class OrderController {
	
	private OrderService os;
	
	public OrderController(OrderService os) {
		this.os = os;
	}
	
	@GetMapping("/{id}")
	public OrderResponse getOrder(@PathVariable Long id) {
		return this.os.get(id);
	}
	
	@PostMapping("/add")
	public boolean add(@RequestBody OrderRequest orderRequest) {
		return this.os.add(orderRequest);
	}
	
    @PatchMapping("/{orderID}/valid")
    public ResponseEntity<Boolean> validOrder(@PathVariable Long orderID) {
        return ResponseEntity.ok(this.os.validOrder(orderID));
    }

    @PostMapping("/refuse")
    public ResponseEntity<List<RefusedProductResponse>> refuse(@RequestBody List<RefusedProductRequest> refusedProductRequests) {
        return ResponseEntity.ok(this.os.processReturns(refusedProductRequests));
    }
	
}
