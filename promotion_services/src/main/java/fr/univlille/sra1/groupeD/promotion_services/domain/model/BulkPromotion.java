package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BulkPromotion extends Promotion {

    private List<String> categories; 
    private List<String> brands;  
    private boolean nearExpiration;

}
