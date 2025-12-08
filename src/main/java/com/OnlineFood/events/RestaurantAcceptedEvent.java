package com.OnlineFood.events;

public class RestaurantAcceptedEvent {
	 
    private String orderId;
    private String restaurantId;
 
    public RestaurantAcceptedEvent() {}
 
    public RestaurantAcceptedEvent(String orderId, String restaurantId) {
        this.orderId = orderId;
        this.restaurantId = restaurantId;
    }
 
    public String getOrderId() {
        return orderId;
    }
 
    public String getRestaurantId() {
        return restaurantId;
    }
 
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
 
    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }
}

