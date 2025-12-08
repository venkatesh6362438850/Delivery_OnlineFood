package com.OnlineFood.Service;


 

import org.springframework.stereotype.Service;
 
@Service
public class OrderWorkflowService {
 
    private final EventProducerService eventProducerService;
 
    public OrderWorkflowService(EventProducerService eventProducerService) {
        this.eventProducerService = eventProducerService;
    }
 
    // Main workflow when OrderCreatedEvent is received
    public void processOrder(com.OnlineFood.events.OrderCreatedEvent event) {
 
        System.out.println("Order created:");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Customer: " + event.getCustomerName());
        System.out.println("Amount: " + event.getAmount());
        System.out.println("Restaurant: " + event.getRestaurantId());
 
        boolean isAvailable = checkRestaurantAvailability(event.getRestaurantId());
 
        if (isAvailable) {
            restaurantAccepted(event);
        } else {
            restaurantRejected(event);
        }
    }
 
    // Dummy restaurant availability check
    private boolean checkRestaurantAvailability(String restaurantId) {
        // your real logic will come here  
        return restaurantId.hashCode() % 2 == 0; // random logic for now
    }
 
    private void restaurantAccepted(com.OnlineFood.events.OrderCreatedEvent event) {
        com.OnlineFood.events.RestaurantAcceptedEvent acceptedEvent =
                new com.OnlineFood.events.RestaurantAcceptedEvent(event.getOrderId(), event.getRestaurantId());
 
        eventProducerService.publishRestaurantAcceptedEvent(acceptedEvent);
 
        System.out.println("Restaurant accepted the order: " + event.getOrderId());
    }
 
    private void restaurantRejected(com.OnlineFood.events.OrderCreatedEvent event) {
        com.OnlineFood.events.RestaurantRejectedEvent rejectedEvent =
                new com.OnlineFood.events.RestaurantRejectedEvent(event.getOrderId(), event.getRestaurantId());
 
        eventProducerService.publishRestaurantRejectedEvent(rejectedEvent);
 
        System.out.println("Restaurant rejected the order: " + event.getOrderId());
    }
}
 