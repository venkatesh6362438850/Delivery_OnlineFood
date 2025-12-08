


package com.OnlineFood;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.OnlineFood.Service.EventListenerService;
import com.OnlineFood.Service.OrderServ;
import com.OnlineFood.Service.RestaurantServ;

@SpringBootApplication
public class DeliveryOnlineFoodApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeliveryOnlineFoodApplication.class, args);
		SpringApplication.run(OrderServ.class, args);
		SpringApplication.run(RestaurantServ.class, args);
		SpringApplication.run(EventListenerService.class, args);
		
	}

}
