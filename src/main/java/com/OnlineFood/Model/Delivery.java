package com.OnlineFood.Model;



import jakarta.persistence.*;

@Entity
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryId;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private Long deliveryPartnerId; 
    private String status;
	public Long getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(Long deliveryId) {
		this.deliveryId = deliveryId;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Long getDeliveryPartnerId() {
		return deliveryPartnerId;
	}
	public void setDeliveryPartnerId(Long deliveryPartnerId) {
		this.deliveryPartnerId = deliveryPartnerId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Delivery(Long deliveryId, Order order, Long deliveryPartnerId, String status) {
		super();
		this.deliveryId = deliveryId;
		this.order = order;
		this.deliveryPartnerId = deliveryPartnerId;
		this.status = status;
	}
	
	public Delivery() {
		super();
	}
	@Override
	public String toString() {
		return "Delivery [deliveryId=" + deliveryId + ", order=" + order + ", deliveryPartnerId=" + deliveryPartnerId
				+ ", status=" + status + "]";
	}

    
    
}

