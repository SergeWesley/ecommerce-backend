package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;

public class Stock {
	
	private String productReference;
	private String productName;
	private int qty;
	private Date expirationDate;
	private String lot;
	
	public Stock(String productReference, String productName, int qty, Date expirationDate, String lot) {
		this.productReference = productReference;
		this.productName = productName;
		this.qty = qty;
		this.expirationDate = expirationDate;
		this.lot = lot;
	}

	public String getProductReference() {
		return productReference;
	}

	public void setProductReference(String productReference) {
		this.productReference = productReference;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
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
