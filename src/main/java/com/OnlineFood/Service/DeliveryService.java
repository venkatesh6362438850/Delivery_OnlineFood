package com.OnlineFood.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.OnlineFood.config.KafkaProducerConfig;
import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;



@Service
public class DeliveryService {
 
    @Autowired
    
    private KafkaProducerService kafkaProducerService;
 
    // Consume "order_confirmed" from Restaurant Service
    @KafkaListener(topics = "order_confirmed", groupId = "food-delivery-group")
    public void consumeOrderConfirmed(OrderConfirmedEvent event) {
        System.out.println("🚚 Received Order Confirmed Event: " + event);
 
        // Simulate assigning delivery partner
        Long deliveryPartnerId = assignDeliveryPartner(event.getOrderId());
 
        // Create "order_out_for_delivery" event
        OrderOutForDeliveryEvent outEvent = new OrderOutForDeliveryEvent(
                event.getOrderId(),
                deliveryPartnerId,
                "Order is out for delivery!",
                "OUT_FOR_DELIVERY"
        );

 
        // Publish event to Kafka
        kafkaProducerService.sendMessage("order_out_for_delivery", outEvent);
        System.out.println("✅ Published 'order_out_for_delivery' event: " + outEvent);
    }
 
    // Simulate partner assignment
    private Long assignDeliveryPartner(Long orderId) {
        System.out.println("Assigning delivery partner for order: " + orderId);
        // You can replace this logic with actual DB or REST call later
        return 2001L; // mock delivery partner ID
   
}
}

