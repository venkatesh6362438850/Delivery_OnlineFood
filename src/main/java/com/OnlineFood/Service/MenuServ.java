package com.OnlineFood.Service;

import java.util.List;

import com.OnlineFood.Model.Menu;

public interface MenuServ 
{
	Menu addMenuItem(Menu item);

    Menu getMenuItemById(Long id);

    List<Menu> getItemsByRestaurant(Long restaurantId);

    Menu updateMenuItem(Long id, Menu item);

    void deleteMenuItem(Long id);

}
