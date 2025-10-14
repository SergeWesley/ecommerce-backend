package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;

public class Stock {
	
//	private String productReference;
//	private String productName;
	private Product product;
	private int qty;
	private Date expirationDate;
	private String lot;
	
	public Stock(Product product, int qty, Date expirationDate, String lot) {
		this.product = product;
		this.qty = qty;
		this.expirationDate = expirationDate;
		this.lot = lot;
	}
	
	public Product getProduct() {
		return this.product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}
	
	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public Date getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getLot() {
		return lot;
	}

	public void setLot(String lot) {
		this.lot = lot;
	}
	
	

}
