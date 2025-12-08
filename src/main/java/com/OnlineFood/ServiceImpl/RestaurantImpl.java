package com.OnlineFood.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.OnlineFood.Dao.RestaurantRepo;
import com.OnlineFood.Model.Restaurant;
import com.OnlineFood.Service.RestaurantServ;

@Service
public class RestaurantImpl implements RestaurantServ 
{

	    @Autowired
	    private RestaurantRepo restaurantRepository;

	    @Override
	    public Restaurant addRestaurant(Restaurant restaurant) {
	        return restaurantRepository.save(restaurant);
	    }

	    @Override
	    public Restaurant getRestaurantById(Long id) {
	        return restaurantRepository.findById(id).orElse(null);
	    }

	    @Override
	    public List<Restaurant> getAllRestaurants() {
	        return restaurantRepository.findAll();
	    }

	    @Override
	    public Restaurant updateRestaurant(Long id, Restaurant restaurant) {
	        Restaurant existing = restaurantRepository.findById(id).orElse(null);
	        if (existing == null) return null;

	        existing.setName(restaurant.getName());
	        existing.setLocation(restaurant.getLocation());
	        existing.setRating(restaurant.getRating());

	        return restaurantRepository.save(existing);
	    }

	    @Override
	    public void deleteRestaurant(Long id) {
	        restaurantRepository.deleteById(id);
	    }
	}


