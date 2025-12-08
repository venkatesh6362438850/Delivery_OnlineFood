package com.OnlineFood.Service;

import java.util.List;

import com.OnlineFood.Model.Order;

public interface OrderServ 
{

	 Order placeOrder(Order order);
	
	 Order getOrderById(Long id);
	
	 Order updateOrderStatus(Long id, String status);
	
	 void deleteOrder(Long id);
	 
	 
	 

}
