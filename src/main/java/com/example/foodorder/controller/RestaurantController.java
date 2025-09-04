package com.example.foodorder.controller;

import com.example.foodorder.dto.AddMenuItemRequest;
import com.example.foodorder.dto.CreateRestaurantRequest;
import com.example.foodorder.model.Restaurant;
import com.example.foodorder.service.RestaurantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantService service;

    public RestaurantController(RestaurantService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Restaurant> onboard(@RequestBody CreateRestaurantRequest req) {
        return ResponseEntity.ok(service.onboard(req));
    }

    @PostMapping("/{id}/menu")
    public ResponseEntity<Restaurant> addMenuItem(@PathVariable("id") String id, @RequestBody AddMenuItemRequest req) {
        return ResponseEntity.ok(service.addMenuItem(id, req));
    }

    @PutMapping("/{id}/menu/price")
    public ResponseEntity<Restaurant> updatePrice(@PathVariable("id") String id,
                                                  @RequestParam String menuItemNameOrId,
                                                  @RequestParam java.math.BigDecimal price) {
        return ResponseEntity.ok(service.updateMenuItemPrice(id, menuItemNameOrId, price));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> get(@PathVariable String id) { return ResponseEntity.ok(service.getById(id)); }

    @GetMapping("/restaurantDetails")
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(service.getAllRestaurants());
    }
}
