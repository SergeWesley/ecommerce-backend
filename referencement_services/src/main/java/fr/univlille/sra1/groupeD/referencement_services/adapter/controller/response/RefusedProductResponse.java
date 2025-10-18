package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response;

public class RefusedProductResponse {

    public String productRef;
    public int qty;
    
    public RefusedProductResponse(String productRef, int qty) {
    	this.productRef = productRef;
    	this.qty = qty;
    }
}
