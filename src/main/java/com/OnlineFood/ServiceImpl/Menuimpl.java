package com.OnlineFood.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.OnlineFood.Dao.MenuRepo;

import com.OnlineFood.Model.Menu;
import com.OnlineFood.Service.MenuServ;

@Service
public class Menuimpl implements MenuServ {

    @Autowired
    private MenuRepo menuItemRepository;

   

    @Override
    public Menu addMenuItem(Menu item) {
        return menuItemRepository.save(item);
    }

    @Override
    public Menu getMenuItemById(Long id) {
        return menuItemRepository.findById(id).orElse(null);
    }

    @Override
    public List<Menu> getItemsByRestaurant(Long restaurantId) {
    	return menuItemRepository.findByRestaurant_RestaurantId(restaurantId);
    }

    @Override
    public Menu updateMenuItem(Long id, Menu item) {
        Menu existing = menuItemRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setItemName(item.getItemName());
        existing.setPrice(item.getPrice());
        existing.setRestaurant(item.getRestaurant());

        return menuItemRepository.save(existing);
    }

    @Override
    public void deleteMenuItem(Long id) {
        menuItemRepository.deleteById(id);
    }
}
