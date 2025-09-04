package com.example.foodorder.service;

import com.example.foodorder.dto.PlaceOrderRequest;
import com.example.foodorder.model.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(PlaceOrderRequest req);
    Order markCompleted(String orderId);
    Order getById(String orderId);
    List<Order> getAllOrders();
}
