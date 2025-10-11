package fr.univlille.sra1.groupeD.promotion_services.infra.dto.response;

import java.math.BigDecimal;
import java.util.Set;

public class CartResponseDto {

    private Long id;
    private Long userId;
    private BigDecimal amountBeforeDiscount;
    private BigDecimal amountAfterDiscount;
    private Set<CartItemResponseDto> items;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public BigDecimal getAmountBeforeDiscount() { return amountBeforeDiscount; }
    public void setAmountBeforeDiscount(BigDecimal amountBeforeDiscount) { this.amountBeforeDiscount = amountBeforeDiscount; }

    public BigDecimal getAmountAfterDiscount() { return amountAfterDiscount; }
    public void setAmountAfterDiscount(BigDecimal amountAfterDiscount) { this.amountAfterDiscount = amountAfterDiscount; }

    public Set<CartItemResponseDto> getItems() { return items; }
    public void setItems(Set<CartItemResponseDto> items) { this.items = items; }
}

