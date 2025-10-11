package fr.univlille.sra1.groupeD.promotion_services.infra.dto.request;

import java.util.Set;

public class CartRequestDto {

    private Set<CartItemRequestDto> items;

    public Set<CartItemRequestDto> getItems() { return items; }
    public void setItems(Set<CartItemRequestDto> items) { this.items = items; }
    
}
