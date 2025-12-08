package com.OnlineFood.Service;

import java.util.List;

import com.OnlineFood.Model.Restaurant;

public interface RestaurantServ
{
	Restaurant addRestaurant(Restaurant restaurant);

    Restaurant getRestaurantById(Long id);

    List<Restaurant> getAllRestaurants();

    Restaurant updateRestaurant(Long id, Restaurant restaurant);

    void deleteRestaurant(Long id);

}
