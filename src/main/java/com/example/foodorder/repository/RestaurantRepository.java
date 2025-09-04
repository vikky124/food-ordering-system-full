package com.example.foodorder.repository;

import com.example.foodorder.model.MenuItem;
import com.example.foodorder.model.Restaurant;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class RestaurantRepository {
    private final Map<String, Restaurant> store = new ConcurrentHashMap<>();

    public Restaurant save(Restaurant r) {
        store.put(r.getId(), r);
        return r;
    }

    public Optional<Restaurant> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Restaurant> findAll() {
        return new ArrayList<>(store.values());
    }

    public void addMenuItem(String restaurantId, MenuItem item) {
        Restaurant r = store.get(restaurantId);
        if (r != null) r.getMenu().add(item);
    }

    public Optional<Restaurant> findByName(String name) {
        return store.values().stream().filter(r -> r.getName().equalsIgnoreCase(name)).findFirst();
    }
}
