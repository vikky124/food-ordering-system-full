package com.example.foodorder.service.impl;

import com.example.foodorder.dto.AddMenuItemRequest;
import com.example.foodorder.dto.CreateRestaurantRequest;
import com.example.foodorder.model.MenuItem;
import com.example.foodorder.model.Restaurant;
import com.example.foodorder.repository.RestaurantRepository;
import com.example.foodorder.service.RestaurantService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository repo;

    public RestaurantServiceImpl(RestaurantRepository repo) { this.repo = repo; }

    @Override
    public Restaurant onboard(CreateRestaurantRequest req) {

        if (req == null) throw new IllegalArgumentException("Request required");
        if (req.name == null || req.name.isBlank()) throw new IllegalArgumentException("Restaurant name required");
        if (req.maxNoOrders < 0) throw new IllegalArgumentException("maxNoOrders cannot be negative");
        if (req.rating < 0.0 || req.rating > 5.0) throw new IllegalArgumentException("rating must be between 0 and 5");
        Restaurant r = new Restaurant(req.name, req.rating, req.maxNoOrders);
        return repo.save(r);
    }

    @Override
    public Restaurant addMenuItem(String restaurantId, AddMenuItemRequest req) {
        var r = repo.findById(restaurantId).orElseThrow(() -> new NoSuchElementException("Restaurant not found"));
        MenuItem item = new MenuItem(req.name, req.price == null ? BigDecimal.ZERO : req.price);
        repo.addMenuItem(restaurantId, item);
        repo.save(r);
        return r;
    }

    @Override
    public Restaurant updateMenuItemPrice(String restaurantId, String menuItemNameOrId, BigDecimal newPrice) {
        var r = repo.findById(restaurantId).orElseThrow(() -> new NoSuchElementException("Restaurant not found"));
        r.getMenu().stream()
                .filter(mi -> mi.getId().equals(menuItemNameOrId) || mi.getName().equalsIgnoreCase(menuItemNameOrId))
                .findFirst()
                .ifPresent(mi -> mi.setPrice(newPrice));
        repo.save(r);
        return r;
    }

    @Override
    public Restaurant getById(String id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Restaurant not found"));
    }

    @Override
    public java.util.List<Restaurant> getAllRestaurants() {
        return repo.findAll();
    }

}
