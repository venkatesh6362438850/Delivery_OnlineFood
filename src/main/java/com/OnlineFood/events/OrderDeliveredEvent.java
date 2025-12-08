package com.OnlineFood.events;

public class OrderDeliveredEvent {
	 
    private Long orderId;
    private String message;
 
    public OrderDeliveredEvent() {}
 
    public OrderDeliveredEvent(Long orderId, String message) {
        this.orderId = orderId;
        this.message = message;
    }
 
    public Long getOrderId() {
        return orderId;
    }
 
    public String getMessage() {
        return message;
    }
}

