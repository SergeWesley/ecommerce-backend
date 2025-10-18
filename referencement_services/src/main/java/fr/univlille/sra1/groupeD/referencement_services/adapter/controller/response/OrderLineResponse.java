package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response;

public class OrderLineResponse {
	
	private String productRef;
	private String productName;
	private int qty;
	
	public String getProductRef() {
		return productRef;
	}
	public void setProductRef(String productRef) {
		this.productRef = productRef;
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
	
}
