package com.OnlineFood.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.OnlineFood.Dao.DeliveryRepo;
import com.OnlineFood.Model.Delivery;
import com.OnlineFood.Service.DeliveryServ;

@Service
public class Deliveryimpl implements DeliveryServ {

    @Autowired
    private DeliveryRepo deliveryRepository;

    @Override
    public Delivery assignDelivery(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery getDeliveryById(Long id) {
        return deliveryRepository.findById(id).orElse(null);
    }

    @Override
    public Delivery updateDeliveryStatus(Long id, String status) {
        Delivery d = deliveryRepository.findById(id).orElse(null);
        if (d == null) return null;

        d.setStatus(status);
        return deliveryRepository.save(d);
    }

    @Override
    public void deleteDelivery(Long id) {
        deliveryRepository.deleteById(id);
    }
}

