package fr.univlille.sra1.groupeD.promotion_services.application.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BulkPromotionRequestDto {
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal discountPercentage;
    private BigDecimal discountValue;

    private List<String> categories;
    private List<String> brands;

    @Schema(defaultValue = "false")
    private boolean nearExpiration;   
}
