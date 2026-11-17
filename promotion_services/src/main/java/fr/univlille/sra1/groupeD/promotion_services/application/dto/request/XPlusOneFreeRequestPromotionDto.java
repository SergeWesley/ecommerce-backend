package fr.univlille.sra1.groupeD.promotion_services.application.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class XPlusOneFreeRequestPromotionDto {

    @NotNull(message = "La liste de références produits ne peut pas être null")
    @Size(min = 1, max = 1, message = "La promotion XPlusOneFree ne peut contenir qu'une seule famille référence produit")
    private List<String> productRefs; 
    private BigDecimal x;
    private LocalDate startDate;
    private LocalDate endDate; 

}
