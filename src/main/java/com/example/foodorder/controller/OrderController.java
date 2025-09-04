package com.example.foodorder.controller;

import com.example.foodorder.dto.PlaceOrderRequest;
import com.example.foodorder.model.Order;
import com.example.foodorder.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Order> place(@RequestBody PlaceOrderRequest req) {
        return ResponseEntity.ok(service.placeOrder(req));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Order> complete(@PathVariable String id) {
        return ResponseEntity.ok(service.markCompleted(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable String id) { return ResponseEntity.ok(service.getById(id)); }


    @GetMapping("/orderDetails")
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(service.getAllOrders());
    }
}
