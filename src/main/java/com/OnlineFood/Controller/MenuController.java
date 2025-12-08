package com.OnlineFood.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.OnlineFood.Model.Menu;
import com.OnlineFood.Service.MenuServ;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuServ menuItemService;

    @PostMapping
    public Menu addMenuItem(@RequestBody Menu item) {
        return menuItemService.addMenuItem(item);
    }

    @GetMapping("/{id}")
    public Menu getMenuItem(@PathVariable Long id) {
        return menuItemService.getMenuItemById(id);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<Menu> getItemsByRestaurant(@PathVariable Long restaurantId) {
        return menuItemService.getItemsByRestaurant(restaurantId);
    }

    @PutMapping("/{id}")
    public Menu updateMenuItem(@PathVariable Long id, @RequestBody Menu item) {
        return menuItemService.updateMenuItem(id, item);
    }

    @DeleteMapping("/{id}")
    public void deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
    }
}

