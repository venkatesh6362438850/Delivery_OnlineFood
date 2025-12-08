package com.OnlineFood.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.OnlineFood.Model.Delivery;
@Repository
public interface DeliveryRepo extends JpaRepository<Delivery, Long> {

}
