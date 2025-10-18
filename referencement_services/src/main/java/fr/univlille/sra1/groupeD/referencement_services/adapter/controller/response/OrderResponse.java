package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response;

import java.util.Date;
import java.util.List;

public class OrderResponse {
	
	private Long numero;
	private Date orderDate;
	private List<OrderLineResponse> orderLines;
	private boolean validated;
	
	public Long getNumero() {
		return numero;
	}
	
	public void setNumero(Long reference) {
		this.numero = reference;
	}
	
	public Date getOrderDate() {
		return orderDate;
	}
	
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	
	public List<OrderLineResponse> getOrderLines() {
		return orderLines;
	}
	
	public void setOrderLines(List<OrderLineResponse> orderLines) {
		this.orderLines = orderLines;
	}

	public boolean isValidated() {
		return validated;
	}

	public void setValidated(boolean validated) {
		this.validated = validated;
	}

}
