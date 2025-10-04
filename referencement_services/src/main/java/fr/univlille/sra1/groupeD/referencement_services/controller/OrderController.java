package fr.univlille.sra1.groupeD.referencement_services.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.domain.model.Customer;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.OrderLine;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderService;

@RestController
@RequestMapping("api/{user}/order")
public class OrderController {
	
	private OrderService orderService;
	
	public OrderController(OrderService os) {
		this.orderService = os;
	}
	
	@PostMapping("/place")
	public ResponseEntity<Void> placeOrder(@PathVariable String user, List<OrderLine> orderLines) {
		// TODO
		return null;
	}
	
	@PatchMapping("/{orderID}/vaild")
	public ResponseEntity<Boolean> validOrder(@PathVariable String user, @PathVariable int orderID) {
		// TODO 
		return null;
	}
	
	@GetMapping("/{orderID}") 
	public ResponseEntity<List<OrderLine>>  getOrder(@PathVariable String user, @PathVariable int orderID) {
		// TODO 
		return null;
	}
	
}
