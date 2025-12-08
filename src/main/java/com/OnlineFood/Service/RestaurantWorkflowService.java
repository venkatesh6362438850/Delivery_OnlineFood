package com.OnlineFood.Service;


import org.springframework.stereotype.Service;

import com.OnlineFood.events.OrderPlacedEvent;
import com.OnlineFood.events.RestaurantAcceptedEvent;
import com.OnlineFood.events.RestaurantRejectedEvent;

import java.util.HashMap;
import java.util.Map;
 
@Service
public class RestaurantWorkflowService {
 
    private final EventProducerService eventProducerService;
 
    private Map<String, Boolean> restaurantAvailability = new HashMap<>();
 
    public RestaurantWorkflowService(EventProducerService eventProducerService) {
        this.eventProducerService = eventProducerService;
    }
 
    public void createRestaurant(String restaurantId, boolean isAvailable) {
        restaurantAvailability.put(restaurantId, isAvailable);
    }
 
    public boolean checkRestaurantAvailability(String restaurantId) {
        return restaurantAvailability.getOrDefault(restaurantId, false);
    }
 
    public void processOrder(OrderPlacedEvent event) {
 
        boolean available = checkRestaurantAvailability(event.getRestaurantId());
 
        if (available) {
            RestaurantAcceptedEvent acceptedEvent =
                new RestaurantAcceptedEvent(event.getOrderId(), event.getRestaurantId());
 
            eventProducerService.publishRestaurantAcceptedEvent(acceptedEvent);
 
        } else {
            RestaurantRejectedEvent rejectedEvent =
                new RestaurantRejectedEvent(event.getOrderId(), event.getRestaurantId());
 
            eventProducerService.publishRestaurantRejectedEvent(rejectedEvent);
        }
    }
}
