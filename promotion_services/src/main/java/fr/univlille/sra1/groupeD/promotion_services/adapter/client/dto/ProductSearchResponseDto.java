package fr.univlille.sra1.groupeD.promotion_services.adapter.client.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchResponseDto {

    private String reference;
    private String name;
    private float price; 
    private Float previousPrice;  
}
