package com.OnlineFood.listener;

 
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderCreatedEvent;
import com.OnlineFood.events.OrderDeliveryEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;
import com.OnlineFood.events.PaymentFailedEvent;
import com.OnlineFood.events.PaymentInitiatedEvent;
import com.OnlineFood.events.PaymentSuccessEvent;
 
@Service
public class OrderEventListener {
 
    // Listen order created
    @KafkaListener(topics = "order_created", groupId = "order-service")
    public void handleOrderCreated(OrderCreatedEvent event) {
        System.out.println(" ORDER CREATED EVENT RECEIVED: " + event);
    }
 
    // Listen order confirmed
    @KafkaListener(topics = "order_confirmed", groupId = "order-service")
    public void handleOrderConfirmed(OrderConfirmedEvent event) {
        System.out.println(" ORDER CONFIRMED EVENT RECEIVED: " + event);
    }
 
    // Listen out for delivery
    @KafkaListener(topics = "order_out_for_delivery", groupId = "order-service")
    public void handleOrderOutForDelivery(OrderOutForDeliveryEvent event) {
        System.out.println(" ORDER OUT FOR DELIVERY EVENT RECEIVED: " + event);
    }
 
    // Listen delivered
    @KafkaListener(topics = "order_delivered", groupId = "order-service")
    public void handleOrderDelivered(OrderDeliveryEvent event) {
        System.out.println(" ORDER DELIVERED EVENT RECEIVED: " + event);
    }
 
    // Listen payment initiated
    @KafkaListener(topics = "payment_initiated", groupId = "order-service")
    public void handlePaymentInitiated(PaymentInitiatedEvent event) {
        System.out.println(" PAYMENT INITIATED EVENT RECEIVED: " + event);
    }
 
    // Listen payment success
    @KafkaListener(topics = "payment_success", groupId = "order-service")
    public void handlePaymentSuccess(PaymentSuccessEvent event) {
        System.out.println(" PAYMENT SUCCESS EVENT RECEIVED: " + event);
    }
 
    // Listen payment failed
    @KafkaListener(topics = "payment_failed", groupId = "order-service")
    public void handlePaymentFailed(PaymentFailedEvent event) {
        System.out.println(" PAYMENT FAILED EVENT RECEIVED: " + event);
    }
}

