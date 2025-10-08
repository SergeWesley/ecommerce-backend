package fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class MarketingOperation {

    private Integer id;
    private Date starting;
    private Date ending;
    private Integer numberRemaining;
    private String code;

    public void removeAnOperation(){
        this.numberRemaining -= 1;
    }

}
