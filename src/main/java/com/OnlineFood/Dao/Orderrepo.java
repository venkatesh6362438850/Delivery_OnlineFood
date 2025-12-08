package com.OnlineFood.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.OnlineFood.Model.Order;
@Repository
public interface Orderrepo extends JpaRepository<Order, Long> {

}
