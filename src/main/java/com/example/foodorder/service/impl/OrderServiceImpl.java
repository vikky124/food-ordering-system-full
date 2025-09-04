package com.example.foodorder.service.impl;

import com.example.foodorder.dto.PlaceOrderItemRequest;
import com.example.foodorder.dto.PlaceOrderRequest;
import com.example.foodorder.exception.InvalidOperationException;
import com.example.foodorder.exception.NotFoundException;
import com.example.foodorder.model.MenuItem;
import com.example.foodorder.model.Order;
import com.example.foodorder.model.OrderItem;
import com.example.foodorder.model.Restaurant;
import com.example.foodorder.model.User;
import com.example.foodorder.model.enums.OrderStatus;
import com.example.foodorder.repository.OrderRepository;
import com.example.foodorder.repository.RestaurantRepository;
import com.example.foodorder.repository.UserRepository;
import com.example.foodorder.selection.SelectionStrategy;
import com.example.foodorder.selection.SelectionStrategy.Candidate;
import com.example.foodorder.selection.SelectionStrategyType;
import com.example.foodorder.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final RestaurantRepository restaurantRepo;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final Map<String, SelectionStrategy> strategies;

    public OrderServiceImpl(RestaurantRepository restaurantRepo,
                            OrderRepository orderRepo,
                            UserRepository userRepo,
                            Map<String, SelectionStrategy> strategies) {
        this.restaurantRepo = restaurantRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.strategies = strategies;
    }

    @Override
    public Order placeOrder(PlaceOrderRequest req) {
        if (req == null || req.items == null || req.items.isEmpty()) throw new InvalidOperationException("Order items required");
        if (req.userId == null || req.userId.isBlank()) throw new InvalidOperationException("userId required");
        User user = userRepo.findById(req.userId).orElseThrow(() -> new NotFoundException("User not found"));

        List<Restaurant> all = restaurantRepo.findAll();
        List<SelectionStrategy.Candidate> candidates = new ArrayList<>();

        for (Restaurant r : all) {
            Map<String, MenuItem> menuById = r.getMenu().stream().collect(Collectors.toMap(MenuItem::getId, m -> m));
            Map<String, MenuItem> menuByName = r.getMenu().stream().collect(Collectors.toMap(m -> m.getName().toLowerCase(), m -> m));
            boolean hasAll = true;
            BigDecimal total = BigDecimal.ZERO;
            List<OrderItem> orderItems = new ArrayList<>();

            for (PlaceOrderItemRequest it : req.items) {
                MenuItem m = null;
                if (it.menuItemId != null) {
                    m = menuById.get(it.menuItemId);
                    if (m == null) m = menuByName.get(it.menuItemId.toLowerCase());
                }
                if (m == null) { hasAll = false; break; }
                total = total.add(m.getPrice().multiply(BigDecimal.valueOf(it.quantity)));
                orderItems.add(new OrderItem(m.getId(), m.getName(), it.quantity, m.getPrice()));
            }
            if (!hasAll) continue;
            if (!r.hasCapacity()) continue;
            candidates.add(new Candidate(r, total, orderItems));
        }

        if (candidates.isEmpty()) {
            Order o = new Order();
            o.setStatus(OrderStatus.REJECTED);
            orderRepo.save(o);
            return o;
        }

        String strategyKey = (req.strategy == null ? SelectionStrategyType.LOWEST_COST : req.strategy).name();
        SelectionStrategy strategy = strategies.get(strategyKey);
        if (strategy == null) throw new InvalidOperationException("Selection strategy not available: " + strategyKey);

        Restaurant chosen = strategy.choose(candidates);
        if (chosen == null) {
            Order o = new Order();
            o.setStatus(OrderStatus.REJECTED);
            orderRepo.save(o);
            return o;
        }

        SelectionStrategy.Candidate chosenCand = candidates.stream().filter(c -> c.restaurant.getId().equals(chosen.getId())).findFirst()
                .orElseThrow(() -> new RuntimeException("Candidate mismatch"));

        Order order = new Order();
        order.setItems(chosenCand.items);
        order.setTotal(chosenCand.total);
        order.setRestaurantId(chosen.getId());
        order.setUserId(user.getId());
        order.setStatus(OrderStatus.ACCEPTED);

        chosen.incrementProcessing();
        restaurantRepo.save(chosen);
        orderRepo.save(order);
        return order;
    }

    @Override
    public Order markCompleted(String orderId) {
        Order o = orderRepo.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found"));
        if (o.getStatus() != OrderStatus.ACCEPTED) throw new InvalidOperationException("Only ACCEPTED orders can be marked COMPLETED");
        o.setStatus(OrderStatus.COMPLETED);
        if (o.getRestaurantId() != null) {
            restaurantRepo.findById(o.getRestaurantId()).ifPresent(r -> {
                r.decrementProcessing();
                restaurantRepo.save(r);
            });
        }
        orderRepo.save(o);
        return o;
    }

    @Override
    public Order getById(String orderId) {
        return orderRepo.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found"));
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }
}
