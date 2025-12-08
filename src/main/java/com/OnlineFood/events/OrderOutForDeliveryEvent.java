package com.OnlineFood.events;

import java.io.Serializable;

public class OrderOutForDeliveryEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long orderId;
    private Long deliveryPartnerId;
    private String message;
    private String status;

    // Default constructor for Kafka/JSON
    public OrderOutForDeliveryEvent() {
    }

    // ✔ Correct constructor with 4 arguments
    public OrderOutForDeliveryEvent(Long orderId, Long deliveryPartnerId,String message ,String status) {
        this.orderId = orderId;
        this.deliveryPartnerId = deliveryPartnerId;
        this.message = message;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getDeliveryPartnerId() {
        return deliveryPartnerId;
    }

    public void setDeliveryPartnerId(Long deliveryPartnerId) {
        this.deliveryPartnerId = deliveryPartnerId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "OrderOutForDeliveryEvent{" +
                "orderId=" + orderId +
                ", deliveryPartnerId=" + deliveryPartnerId +
                ", message='" + message + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
