package com.OnlineFood.events;

public class OrderCreatedEvent {
	 
    private String orderId;
    private String customerName;
    private double amount;
    private String restaurantId;
 
  
 
    public OrderCreatedEvent(String orderId, String customerName, double amount, String restaurantId) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.amount = amount;
		this.restaurantId = restaurantId;
	}

	// ------ Getters ------
    public String getOrderId() {
        return orderId;
    }
 
    public String getCustomerName() {
        return customerName;
    }
 
    public double getAmount() {
        return amount;
    }
 
    public String getRestaurantId() {
        return restaurantId;
    }
 
    // ------ Setters ------
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
 
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
 
    public void setAmount(double amount) {
        this.amount = amount;
    }
 
    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }
}
