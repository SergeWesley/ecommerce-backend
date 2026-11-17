package fr.univlille.sra1.groupeD.promotion_services.application.dto.response;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

    private Integer id;
    private String name;
    private float price;
    private float promotion;
    private Float priceOnSale;
    private Integer brandId;
    private Date expires;
    
}
