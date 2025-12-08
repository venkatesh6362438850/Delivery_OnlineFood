package com.OnlineFood.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.OnlineFood.events.RestaurantEvent;



@Service
public class RestaurantEventProducer {

    private static final String RESTAURANT_TOPIC = "restaurant_events";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void publishRestaurantEvent(RestaurantEvent event) {
        System.out.println("📤 Publishing Restaurant Event: " + event);
        kafkaTemplate.send(RESTAURANT_TOPIC, event);
    }
}
