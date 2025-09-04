package com.example.foodorder.dto;

import java.math.BigDecimal;

public class AddMenuItemRequest {
    public String name;
    public BigDecimal price;

    public AddMenuItemRequest() {}
    public AddMenuItemRequest(String name, BigDecimal price) { this.name = name; this.price = price; }
}
