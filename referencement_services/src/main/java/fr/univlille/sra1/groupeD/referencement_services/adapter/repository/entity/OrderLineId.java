package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class OrderLineId implements Serializable {

    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "product_ref")
    private String productRef;
    
    public OrderLineId() {}

    public OrderLineId(Long orderId, String productRef) {
        this.orderId = orderId;
        this.productRef = productRef;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderLineId)) return false;
        OrderLineId that = (OrderLineId) o;
        return Objects.equals(orderId, that.orderId) &&
               Objects.equals(productRef, that.productRef);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, productRef);
    }

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getProductRef() {
		return productRef;
	}

	public void setProductRef(String productRef) {
		this.productRef = productRef;
	}

}
