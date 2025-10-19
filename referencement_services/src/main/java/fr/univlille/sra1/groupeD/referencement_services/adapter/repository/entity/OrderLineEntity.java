package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(schema="referencement",name = "order_lines")
public class OrderLineEntity {
	
	@EmbeddedId
	private OrderLineId orderId;
	
	@Column(name = "product_name", nullable = false)
	private String productName;
	
	@Column(name = "product_reference", nullable = false)
	private String productRef;
	
	@Column(nullable = false)
	private int qty;
	
	@Column(name = "withdrawal_date_limite")
	private Date withdrawalDateLimit; 
	
	@Column(name = "is_returned")
	private Boolean isReturned;
	

	@ManyToOne(fetch = FetchType.LAZY)
	@MapsId("orderId") 
	@JoinColumn(name = "order_id")
	private OrderEntity order;
	
	public OrderLineId getOrderId() {
		return orderId;
	}

	public void setOrderId(OrderLineId orderId) {
		this.orderId = orderId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductRef() {
		return productRef;
	}

	public void setProductRef(String productRef) {
		this.productRef = productRef;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public Date getWithdrawalDateLimit() {
		return withdrawalDateLimit;
	}

	public void setWithdrawalDateLimit(Date withdrawalDateLimit) {
		this.withdrawalDateLimit = withdrawalDateLimit;
	}

	public Boolean getIsReturned() {
		return isReturned;
	}

	public void setIsReturned(Boolean isReturned) {
		this.isReturned = isReturned;
	}

	public OrderEntity getOrder() {
		return order;
	}

	public void setOrder(OrderEntity order) {
		this.order = order;
	}
	
}

