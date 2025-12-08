package com.OnlineFood.Service;



import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
 
@Service
public class EventListenerService {
 
    //  Order Created
    @KafkaListener(topics = "order_created", groupId = "food-delivery-group")
    public void handleOrderCreated(String message) {
        System.out.println(" Order Created Event Received → " + message);
    }
 
    //  Order Confirmed
    @KafkaListener(topics = "order_confirmed", groupId = "food-delivery-group")
    public void handleOrderConfirmed(String message) {
        System.out.println(" Order Confirmed Event Received → " + message);
    }
 
    //  Order Out for Delivery
    @KafkaListener(topics = "order_out_for_delivery", groupId = "food-delivery-group")
    public void handleOrderOutForDelivery(String message) {
        System.out.println(" Out For Delivery Event Received → " + message);
    }
 
    //  Order Delivered
    @KafkaListener(topics = "order_delivered", groupId = "food-delivery-group")
    public void handleOrderDelivered(String message) {
        System.out.println(" Delivered Event Received → " + message);
    }
 
    //  Payment Initiated
    @KafkaListener(topics = "payment_initiated", groupId = "food-delivery-group")
    public void handlePaymentInitiated(String message) {
        System.out.println(" Payment Initiated Event Received → " + message);
    }
 
    //  Payment Success
    @KafkaListener(topics = "payment_success", groupId = "food-delivery-group")
    public void handlePaymentSuccess(String message) {
        System.out.println(" Payment Success Event Received → " + message);
    }
 
    // Payment Failed
    @KafkaListener(topics = "payment_failed", groupId = "food-delivery-group")
    public void handlePaymentFailed(String message) {
        System.out.println(" Payment Failed Event Received → " + message);
    }
}
 
