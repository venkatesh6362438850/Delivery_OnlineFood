package com.OnlineFood.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.OnlineFood.Dao.Orderrepo;
import com.OnlineFood.Model.Order;
import com.OnlineFood.Service.KafkaProducerService;
import com.OnlineFood.Service.OrderServ;



@Service
public class Orderimpl implements OrderServ
{
	 @Autowired
     private KafkaProducerService kafkaProducerService;

	    @Autowired
	    private Orderrepo orderRepository;

	    @Override
	    public Order placeOrder(Order order) {
	        return orderRepository.save(order);
	    }

	    @Override
	    public Order getOrderById(Long id) {
	        return orderRepository.findById(id).orElse(null);
	    }

	   

	    @Override
	    public Order updateOrderStatus(Long id, String status) {
	        Order order = orderRepository.findById(id).orElse(null);
	        if (order == null) return null;

	        order.setStatus(status);
	        return orderRepository.save(order);
	    }

	    @Override
	    public void deleteOrder(Long id) {
	        orderRepository.deleteById(id);
	    }
	    
	    public void createOrder(Order order) 
	    {
	       
	        
	        orderRepository.save(order);
	        kafkaProducerService.sendMessage("order_created", "Order created with ID: " + order.getOrderId());
	    }

		
	}



