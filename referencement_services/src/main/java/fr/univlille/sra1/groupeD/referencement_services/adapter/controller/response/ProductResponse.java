package fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response;

import java.util.List;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.TypeRequest;

public class ProductResponse {

    public String reference;
    public String name;
    public float price;
    public float basePrice;
    public Float previousPrice;
    public List<CategoryResponse> categories;
    public List<StockResponse> stock;
    public TypeRequest type;

}
