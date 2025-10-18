package fr.univlille.sra1.groupeD.referencement_services.domain.model;

import java.util.Date;

public class OrderLine {
			
	private String productName;
	private String productRef;
	private int qty;
	private Date withdrawalDateLimit; 
	private Boolean isReturned;
	
	
	public OrderLine(String productName, String productRef, int qty, Date withdrawalDateLimit, Boolean isReturned) {
		this.productName = productName;
		this.productRef = productRef;
		this.qty = qty;
		this.withdrawalDateLimit = withdrawalDateLimit;
		this.isReturned = isReturned;
	}
	
	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductRef() {
		return productRef;
	}

	public void setProductRef(String productRef) {
		this.productRef = productRef;
	}



	public int getQty() {
		return qty;
	}


	public void setQty(int qty) {
		this.qty = qty;
	}


	public Date getWithdrawalDateLimit() {
		return withdrawalDateLimit;
	}


	public void setWithdrawalDateLimit(Date withdrawalDateLimit) {
		this.withdrawalDateLimit = withdrawalDateLimit;
	}


	public Boolean getIsReturned() {
		return isReturned;
	}


	public void setIsReturned(Boolean isReturned) {
		this.isReturned = isReturned;
	}

	
	
}
