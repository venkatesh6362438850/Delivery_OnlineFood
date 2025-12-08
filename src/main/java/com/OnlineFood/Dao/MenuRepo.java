package com.OnlineFood.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.OnlineFood.Model.Menu;
@Repository
public interface MenuRepo extends JpaRepository<Menu, Long>{
	 List<Menu> findByRestaurant_RestaurantId(Long restaurantId);
}
