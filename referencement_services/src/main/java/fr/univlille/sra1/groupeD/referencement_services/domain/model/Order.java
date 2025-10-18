package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;
import java.util.List;

public class Order {
	
	private Long numero;
	private Date orderDate;
	private List<OrderLine> orderLines;
	private boolean validated;
	
	public Order(Long numero, Date orderDate, List<OrderLine> orderLines, boolean validated) {
		this.numero = numero;
		this.orderDate = orderDate;
		this.orderLines = orderLines;
		this.validated = validated;
	}

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public List<OrderLine> getOrderLines() {
		return orderLines;
	}

	public void setOrderLines(List<OrderLine> orderLines) {
		this.orderLines = orderLines;
	}

	public boolean isValidated() {
		return validated;
	}

	public void setValidated(boolean validated) {
		this.validated = validated;
	}
	

}
