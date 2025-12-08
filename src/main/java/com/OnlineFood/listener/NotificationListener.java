package com.OnlineFood.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


 
@Service
public class NotificationListener 
{
 
    @KafkaListener(topics = {"order_created", "order_confirmed", "order_out_for_delivery"}, groupId = "notification-group")
    public void handleAll(Object event) 
    {
        System.out.println("Notification event: " + event);
        // Map event type and send email/SMS/push
    }
}
