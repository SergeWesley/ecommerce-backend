package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private Integer id;
    private String name;
    private float price;
    private float promotion;
    private Float priceOnSale;
    private Integer brandId;
    private Date expires;


}
