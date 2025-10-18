package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response;

import java.util.Date;
import java.util.List;

public class OrderResponse {
	
	private Long reference;
	private Date orderDate;
	private List<OrderLineResponse> orderLines;
	
	public Long getReference() {
		return reference;
	}
	
	public void setReference(Long reference) {
		this.reference = reference;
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

}
