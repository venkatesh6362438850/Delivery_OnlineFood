package com.OnlineFood.listener;



import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.OnlineFood.Service.OrderWorkflowService;
import com.OnlineFood.events.OrderCreatedEvent;
import com.OnlineFood.events.RestaurantAcceptedEvent;
import com.OnlineFood.events.RestaurantRejectedEvent;
 
@Service
public class RestaurantEventListener {
 
    private final OrderWorkflowService orderWorkflowService;
 
    public RestaurantEventListener(OrderWorkflowService orderWorkflowService) {
        this.orderWorkflowService = orderWorkflowService;
    }
 
    // --------------------------
    // LISTEN TO ORDER CREATED EVENT
    // --------------------------
    @KafkaListener(topics = "order-created", groupId = "order-group")
    public void handleOrderCreated(OrderCreatedEvent event) {
 
        System.out.println("Received OrderCreatedEvent:");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Customer: " + event.getCustomerName());
        System.out.println("Amount: " + event.getAmount());
 
        orderWorkflowService.processOrder(event);
    }
 
    // --------------------------
    // LISTEN TO RESTAURANT ACCEPTED EVENT
    // --------------------------
    @KafkaListener(topics = "restaurant-accepted", groupId = "order-group")
    public void handleRestaurantAccepted(RestaurantAcceptedEvent event) {
        System.out.println("Restaurant accepted order: " + event.getOrderId());
    }
 
    // --------------------------
    // LISTEN TO RESTAURANT REJECTED EVENT
    // --------------------------
    @KafkaListener(topics = "restaurant-rejected", groupId = "order-group")
    public void handleRestaurantRejected(RestaurantRejectedEvent event) {
        System.out.println("Restaurant rejected order: " + event.getOrderId());
    }
}
 