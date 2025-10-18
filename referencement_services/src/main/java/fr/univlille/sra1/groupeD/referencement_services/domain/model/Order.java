package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;
import java.util.List;

public class Order {
	
	private Long numero;
	private Date orderDate;
	private List<OrderLine> articles;
	
	public Order(Long numero, Date orderDate, List<OrderLine> articles) {
		this.numero = numero;
		this.orderDate = orderDate;
		this.articles = articles;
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

	public List<OrderLine> getArticles() {
		return articles;
	}

	public void setArticles(List<OrderLine> articles) {
		this.articles = articles;
	}
	
	
	

}
