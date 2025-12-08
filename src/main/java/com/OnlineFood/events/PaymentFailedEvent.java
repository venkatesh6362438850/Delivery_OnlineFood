package com.OnlineFood.events;



public class PaymentFailedEvent {
 
    private Long orderId;
    private String reason;
 
    public PaymentFailedEvent() {}
 
    public PaymentFailedEvent(Long orderId, String reason) {
        this.orderId = orderId;
        this.reason = reason;
    }
 
    public Long getOrderId() {
        return orderId;
    }
 
    public String getReason() {
        return reason;
    }
}

