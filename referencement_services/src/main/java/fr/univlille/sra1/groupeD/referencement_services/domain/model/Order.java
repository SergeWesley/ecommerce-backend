package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;
import java.util.List;

public class Order {
	
	private int numero;
	private Date orderDate;
	private Customer client;
	private List<OrderLine> articles;
	
	public Order(int numero, Date orderDate, Customer client, List<OrderLine> articles) {
		this.numero = numero;
		this.orderDate = orderDate;
		this.client = client;
		this.articles = articles;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public Customer getClient() {
		return client;
	}

	public void setClient(Customer client) {
		this.client = client;
	}

	public List<OrderLine> getArticles() {
		return articles;
	}

	public void setArticles(List<OrderLine> articles) {
		this.articles = articles;
	}
	
	
	

}
