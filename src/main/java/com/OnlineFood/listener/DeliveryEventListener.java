package com.OnlineFood.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;
 

 
@Service
public class DeliveryEventListener {
 
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
 
    private static final String OUT_FOR_DELIVERY_TOPIC = "order_out_for_delivery";
 
    @KafkaListener(topics = "order_confirmed", groupId = "delivery-service-group")
    public void handleOrderConfirmed(OrderConfirmedEvent event) {
        System.out.println("✅ Received order confirmation: " + event.getOrderId());
 
        // Assign delivery partner (dummy logic)
        Long deliveryPartnerId = 2001L;
 
        // Publish new event
        OrderOutForDeliveryEvent outEvent =
                new OrderOutForDeliveryEvent(event.getOrderId(), deliveryPartnerId, "OUT_FOR_DELIVERY","Order_Delivery");
 
        kafkaTemplate.send(OUT_FOR_DELIVERY_TOPIC, outEvent);
        System.out.println("🚚 Order " + event.getOrderId() + " is now out for delivery!");
    }
}
