package com.example.foodorder.selection;

import com.example.foodorder.model.OrderItem;
import com.example.foodorder.model.Restaurant;
import java.math.BigDecimal;
import java.util.List;

public interface SelectionStrategy {
    Restaurant choose(List<Candidate> candidates);

    class Candidate {
        public final Restaurant restaurant;
        public final BigDecimal total;
        public final List<OrderItem> items;

        public Candidate(Restaurant restaurant, BigDecimal total, List<OrderItem> items) {
            this.restaurant = restaurant; this.total = total; this.items = items;
        }
    }
}
