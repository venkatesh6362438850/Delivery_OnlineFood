package com.OnlineFood.events;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
 
@Service
public class OrderEventProducer {
 
    private final KafkaTemplate<String, Object> kafkaTemplate;
 
    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
 
    public void publishOrderDelivered(OrderDeliveredEvent event) {
        kafkaTemplate.send("order_delivered", event);
    }
 
    public void publishPaymentInitiated(PaymentInitiatedEvent event) {
        kafkaTemplate.send("payment_initiated", event);
    }
 
    public void publishPaymentSuccess(PaymentSuccessEvent event) {
        kafkaTemplate.send("payment_success", event);
    }
 
    public void publishPaymentFailed(PaymentFailedEvent event) {
        kafkaTemplate.send("payment_failed", event);
    }
}
