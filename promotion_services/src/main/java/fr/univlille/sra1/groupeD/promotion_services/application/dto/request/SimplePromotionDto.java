package fr.univlille.sra1.groupeD.promotion_services.application.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SimplePromotionDto {

    private Integer percentage;
    private Integer valueToReduce;
    private Integer codeRemaining;
    private Long code;
}
