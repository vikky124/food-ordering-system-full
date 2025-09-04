package com.example.foodorder.dto;

import com.example.foodorder.selection.SelectionStrategyType;
import java.util.List;

public class PlaceOrderRequest {
    public List<PlaceOrderItemRequest> items;
    public SelectionStrategyType strategy = SelectionStrategyType.LOWEST_COST;
    public String userId;
}
