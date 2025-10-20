package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class XPlusOneFreePromotion extends AdvancedPromotion{

    private Long id;
    private Integer x;


}
