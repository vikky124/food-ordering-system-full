package com.example.foodorder.service;

import com.example.foodorder.dto.AddMenuItemRequest;
import com.example.foodorder.dto.CreateRestaurantRequest;
import com.example.foodorder.model.Restaurant;

import java.util.List;

public interface RestaurantService {
    Restaurant onboard(CreateRestaurantRequest req);
    Restaurant addMenuItem(String restaurantId, AddMenuItemRequest req);
    Restaurant updateMenuItemPrice(String restaurantId, String menuItemNameOrId, java.math.BigDecimal newPrice);
    Restaurant getById(String id);
    List<Restaurant> getAllRestaurants();
}
