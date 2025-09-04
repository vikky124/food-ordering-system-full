package com.example.foodorder.model;

import java.math.BigDecimal;
import java.util.UUID;

public class MenuItem {
    private String id = UUID.randomUUID().toString();
    private String name;
    private BigDecimal price;

    public MenuItem() {}
    public MenuItem(String name, BigDecimal price) { this.name = name; this.price = price; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
