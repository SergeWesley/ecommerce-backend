package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.application.service.OrderService;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.OrderLine;

@RestController
@RequestMapping("api/order")
public class OrderController {
	
	private OrderService os;
	
	public OrderController(OrderService os) {
		this.os = os;
	}
	
	@PostMapping("/place")
	public ResponseEntity<Void> placeOrder(List<OrderLine> orderLines) {
		// TODO
		return null;
	}
	
	@PatchMapping("/{orderID}/vaild")
	public ResponseEntity<Boolean> validOrder(@PathVariable int orderID) {
		// TODO 
		return null;
	}
	
	@GetMapping("/{orderID}") 
	public ResponseEntity<List<OrderLine>>  getOrder(@PathVariable int orderID) {
		// TODO 
		return null;
	}
	
}
