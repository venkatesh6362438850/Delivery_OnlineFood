package com.OnlineFood.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.OnlineFood.Model.Restaurant;
@Repository
public interface RestaurantRepo  extends JpaRepository<Restaurant, Long>{

}
