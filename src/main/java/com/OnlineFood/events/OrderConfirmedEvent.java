package com.OnlineFood.events;

import java.io.Serializable;

public class OrderConfirmedEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long orderId;
    private Long restaurantId;
    private String message;
    private String status;

    // Default constructor (required by Kafka / Jackson)
    public OrderConfirmedEvent() {
    }

    // Parameterized constructor
    public OrderConfirmedEvent(Long orderId, Long restaurantId, String message, String status) {
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.message = message;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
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
        return "OrderConfirmedEvent{" +
                "orderId=" + orderId +
                ", restaurantId=" + restaurantId +
                ", message='" + message + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
