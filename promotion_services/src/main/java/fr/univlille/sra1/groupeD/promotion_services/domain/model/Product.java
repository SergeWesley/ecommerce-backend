package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private String reference;
    private String name;
	private float price;
    private Float previousPrice;
    // private Integer id;
    // private String name;
    // private float price;
    // private float promotion;
    // private Float priceOnSale;
    // private Integer brandId;
    // private Date expires;


}
