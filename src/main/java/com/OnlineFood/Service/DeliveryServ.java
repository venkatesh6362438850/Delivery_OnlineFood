package com.OnlineFood.Service;

import com.OnlineFood.Model.Delivery;

public interface DeliveryServ
{
	 Delivery assignDelivery(Delivery delivery);

	    Delivery getDeliveryById(Long id);

	    Delivery updateDeliveryStatus(Long id, String status);

	    void deleteDelivery(Long id);

}
