package com.OnlineFood.Service;

import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    // 📨 Listen to Order Created Events (STRING)
    @KafkaListener(topics = "order_created", groupId = "food-delivery-group")
    public void onOrderCreated(String message) {
        System.out.println("📩 Notification: A new order was placed! Details: " + message);
        sendNotification("New Order Received", "Your order has been created successfully!");
    }

    // 📨 Listen to Order Confirmed Events (POJO)
    @KafkaListener(topics = "order_confirmed", groupId = "food-delivery-group")
    public void onOrderConfirmed(OrderConfirmedEvent event) {
        System.out.println("📩 Notification: Order confirmed! " + event);
        sendNotification("Order Confirmed", "Your order is confirmed by the restaurant!");
    }

    // 📨 Listen to Order Out For Delivery Events (POJO)
    @KafkaListener(topics = "order_out_for_delivery", groupId = "food-delivery-group")
    public void onOrderOutForDelivery(OrderOutForDeliveryEvent event) {
        System.out.println("📩 Notification: Order is out for delivery! " + event);
        sendNotification("Out for Delivery", "Your order is on its way!");
    }

    // 🔔 Common Notification Method
    private void sendNotification(String title, String message) {
        System.out.println("🔔 [" + title + "]: " + message);
        // TODO: Integrate Email / SMS / Mobile Push / WebSocket
    }
}
