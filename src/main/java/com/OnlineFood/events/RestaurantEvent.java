package com.OnlineFood.events;

import java.io.Serializable;

public class RestaurantEvent implements Serializable {

    private Long restaurantId;
    private String message;

    public RestaurantEvent() {}

    public RestaurantEvent(Long restaurantId, String message) {
        this.restaurantId = restaurantId;
        this.message = message;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "RestaurantEvent{restaurantId=" + restaurantId + ", message='" + message + "'}";
    }
}
