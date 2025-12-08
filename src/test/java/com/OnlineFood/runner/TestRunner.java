package com.OnlineFood.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.OnlineFood.Service.EventProducerService;
import com.OnlineFood.events.OrderConfirmedEvent;
import com.OnlineFood.events.OrderCreatedEvent;
import com.OnlineFood.events.OrderDeliveredEvent;
import com.OnlineFood.events.OrderOutForDeliveryEvent;
import com.OnlineFood.events.PaymentFailedEvent;
import com.OnlineFood.events.PaymentInitiatedEvent;
import com.OnlineFood.events.PaymentSuccessEvent;
 

@Component
public class TestRunner implements CommandLineRunner {
 
    private final EventProducerService eventProducer;
 
    public TestRunner(EventProducerService eventProducer) {
        this.eventProducer = eventProducer;
    }
 
    @Override
    public void run(String... args) throws Exception {
 
        System.out.println("======= STARTING EVENT TEST FLOW =======");
 
        //  ORDER CREATED
        OrderCreatedEvent created = new OrderCreatedEvent(
                "ORD1001",
                "Venkatesh",
                499.99,
                "REST2002"
        );
        eventProducer.sendOrderCreatedEvent(created);
        System.out.println("ORDER CREATED EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  ORDER CONFIRMED BY RESTAURANT
        OrderConfirmedEvent confirmed = new OrderConfirmedEvent(
               
        );
        eventProducer.sendOrderConfirmedEvent(confirmed);
        System.out.println("ORDER CONFIRMED EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  ORDER OUT FOR DELIVERY
        OrderOutForDeliveryEvent out = new OrderOutForDeliveryEvent(
             
        );
        eventProducer.sendOrderOutForDeliveryEvent(out);
        System.out.println("ORDER OUT FOR DELIVERY EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  ORDER DELIVERED
        OrderDeliveredEvent delivered = new OrderDeliveredEvent(
                      );
        eventProducer.sendOrderDeliveredEvent(delivered);
        System.out.println("ORDER DELIVERED EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  PAYMENT INITIATED
        PaymentInitiatedEvent paymentInit = new PaymentInitiatedEvent(
                     );
        eventProducer.sendPaymentInitiatedEvent(paymentInit);
        System.out.println("PAYMENT INITIATED EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  PAYMENT SUCCESS
        PaymentSuccessEvent success = new PaymentSuccessEvent(
                        );
        eventProducer.sendPaymentSuccessEvent(success);
        System.out.println("PAYMENT SUCCESS EVENT SENT");
 
        Thread.sleep(2000);
 
 
        //  PAYMENT FAILED (Example)
        PaymentFailedEvent failed = new PaymentFailedEvent(
                );
        eventProducer.sendPaymentFailedEvent(failed);
        System.out.println("PAYMENT FAILED EVENT SENT");
 
        System.out.println("======= ALL EVENTS SENT SUCCESSFULLY =======");
    }
}

 
