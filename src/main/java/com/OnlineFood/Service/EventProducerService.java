package com.OnlineFood.Service;



import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderCreatedEvent;
import com.OnlineFood.events.OrderDeliveredEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;
import com.OnlineFood.events.PaymentFailedEvent;
import com.OnlineFood.events.PaymentInitiatedEvent;
import com.OnlineFood.events.PaymentSuccessEvent;
import com.OnlineFood.events.RestaurantAcceptedEvent;
import com.OnlineFood.events.RestaurantRejectedEvent;
 
@Service
public class EventProducerService {
 
    private final KafkaTemplate<String, Object> kafkaTemplate;
 
    public EventProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
 
    private static final String RESTAURANT_ACCEPTED_TOPIC = "restaurant_accepted";
    private static final String RESTAURANT_REJECTED_TOPIC = "restaurant_rejected";
 
    // Publish Accepted Event
    public void publishRestaurantAcceptedEvent(RestaurantAcceptedEvent event) {
        kafkaTemplate.send(RESTAURANT_ACCEPTED_TOPIC, event);
        System.out.println("Published RestaurantAcceptedEvent: " + event.getOrderId());
    }
 
    // Publish Rejected Event
    public void publishRestaurantRejectedEvent(RestaurantRejectedEvent event) {
        kafkaTemplate.send(RESTAURANT_REJECTED_TOPIC, event);
        System.out.println("Published RestaurantRejectedEvent: " + event.getOrderId());
        
    }
     // ORDER CREATED
        public void sendOrderCreatedEvent(OrderCreatedEvent event) {
            kafkaTemplate.send("order_created", event);
            System.out.println("Sent: ORDER_CREATED");
        }

        // ORDER CONFIRMED
        public void sendOrderConfirmedEvent(OrderConfirmedEvent event) {
            kafkaTemplate.send("order_confirmed", event);
            System.out.println("Sent: ORDER_CONFIRMED");
        }

        // OUT FOR DELIVERY
        public void sendOrderOutForDeliveryEvent(OrderOutForDeliveryEvent event) {
            kafkaTemplate.send("order_out_for_delivery", event);
            System.out.println("Sent: ORDER_OUT_FOR_DELIVERY");
        }

        // ORDER DELIVERED
        public void sendOrderDeliveredEvent(OrderDeliveredEvent event) {
            kafkaTemplate.send("order_delivered", event);
            System.out.println("Sent: ORDER_DELIVERED");
        }

        // PAYMENT INITIATED
        public void sendPaymentInitiatedEvent(PaymentInitiatedEvent event) {
            kafkaTemplate.send("payment_initiated", event);
            System.out.println("Sent: PAYMENT_INITIATED");
        }

        // PAYMENT SUCCESS
        public void sendPaymentSuccessEvent(PaymentSuccessEvent event) {
            kafkaTemplate.send("payment_success", event);
            System.out.println("Sent: PAYMENT_SUCCESS");
        }

        // PAYMENT FAILED
        public void sendPaymentFailedEvent(PaymentFailedEvent event) {
            kafkaTemplate.send("payment_failed", event);
            System.out.println("Sent: PAYMENT_FAILED");
    }
}
