package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;
import java.util.List;

public class Product {

	private String reference; 
	private String name;
	private float price; 
	private Date expires; 
	private List<Category> categories;
	private List<Stock> stock;
	private final Type type;
	
	public Product(String reference, String name, float price, Date expires, List<Category> categories,
			List<Stock> stock, Type type) {
		this.reference = reference;
		this.name = name;
		this.price = price;
		this.expires = expires;
		this.categories = categories;
		this.stock = stock;
		this.type = type;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public Date getExpires() {
		return expires;
	}

	public void setExpires(Date expires) {
		this.expires = expires;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public List<Stock> getStock() {
		return stock;
	}

	public void setStock(List<Stock> stock) {
		this.stock = stock;
	}

	public Type getType() {
		return type;
	}

}
