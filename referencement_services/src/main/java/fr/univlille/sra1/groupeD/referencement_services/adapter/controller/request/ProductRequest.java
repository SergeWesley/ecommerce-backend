package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request;

import java.util.Set;

public class ProductRequest {
	
	public String reference;
	public String name;
	public float price;
	public Set<CategoryRequest> categories;
	public TypeRequest type;

}
