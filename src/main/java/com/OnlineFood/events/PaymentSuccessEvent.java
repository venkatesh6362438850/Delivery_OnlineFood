package com.OnlineFood.events;



public class PaymentSuccessEvent {
 
    private Long orderId;
    private String message;
 
    public PaymentSuccessEvent() {}
 
    public PaymentSuccessEvent(Long orderId, String message) {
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

