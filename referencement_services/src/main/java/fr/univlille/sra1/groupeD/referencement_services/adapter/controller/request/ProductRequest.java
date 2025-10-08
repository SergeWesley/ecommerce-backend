package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request;

import java.util.Date;
import java.util.List;

public class ProductRequest {
	
	public String reference;
	public String name;
	public float price;
	public Date expires;
	public List<CategoryRequest> categories;
	public TypeRequest type;

}
