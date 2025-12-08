package com.OnlineFood.events;



public class OrderDeliveryEvent {
 
    private Long orderId;
    private String deliveryStatus;   // OUT_FOR_DELIVERY, DELIVERED
    private String deliveryAgent;
    private String comments;
 
    public OrderDeliveryEvent() {
    }
 
    public OrderDeliveryEvent(Long orderId, String deliveryStatus, String deliveryAgent, String comments) {
        this.orderId = orderId;
        this.deliveryStatus = deliveryStatus;
        this.deliveryAgent = deliveryAgent;
        this.comments = comments;
    }
 
    public Long getOrderId() {
        return orderId;
    }
 
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
 
    public String getDeliveryStatus() {
        return deliveryStatus;
    }
 
    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }
 
    public String getDeliveryAgent() {
        return deliveryAgent;
    }
 
    public void setDeliveryAgent(String deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
    }
 
    public String getComments() {
        return comments;
    }
 
    public void setComments(String comments) {
        this.comments = comments;
    }
 
    @Override
    public String toString() {
        return "OrderDeliveryEvent{" +
                "orderId=" + orderId +
                ", deliveryStatus='" + deliveryStatus + '\'' +
                ", deliveryAgent='" + deliveryAgent + '\'' +
                ", comments='" + comments + '\'' +
                '}';
    }
}
 
