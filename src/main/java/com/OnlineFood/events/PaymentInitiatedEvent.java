package com.OnlineFood.events;



public class PaymentInitiatedEvent {
 
    private Long orderId;
    private double amount;
 
    public PaymentInitiatedEvent() {}
 
    public PaymentInitiatedEvent(Long orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }
 
    public Long getOrderId() {
        return orderId;
    }
 
    public double getAmount() {
        return amount;
    }
}
 

