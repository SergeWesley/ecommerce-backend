package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;

public class OrderLine {
			
	private Product product;
	private int qty;
	private Date withdrawalDate; 
	private Boolean isReturned;
	
	
	public OrderLine(Product product, int qty, Date withdrawalDate, Boolean isReturned) {
		this.product = product;
		this.qty = qty;
		this.withdrawalDate = withdrawalDate;
		this.isReturned = isReturned;
	}


	public Product getProduct() {
		return product;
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


	public Date getWithdrawalDate() {
		return withdrawalDate;
	}


	public void setWithdrawalDate(Date withdrawalDate) {
		this.withdrawalDate = withdrawalDate;
	}


	public Boolean getIsReturned() {
		return isReturned;
	}


	public void setIsReturned(Boolean isReturned) {
		this.isReturned = isReturned;
	}

	
	
}
