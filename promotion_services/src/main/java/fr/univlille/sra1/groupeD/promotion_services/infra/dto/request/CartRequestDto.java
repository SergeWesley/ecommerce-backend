package fr.univlille.sra1.groupeD.promotion_services.infra.dto.request;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CartRequestDto {

    private List<String> items;

    private UserDto user;
    
}
