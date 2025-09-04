package com.example.foodorder.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Restaurant {
    private String id = UUID.randomUUID().toString();
    private String name;
    private double rating;
    private int maxNoOrders;
    private int currentProcessingOrders = 0;
    private final List<MenuItem> menu = new ArrayList<>();

    public Restaurant() {}
    public Restaurant(String name, double rating, int maxNoOrders) {
        this.name = name; this.rating = rating; this.maxNoOrders = maxNoOrders;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public int getMaxNoOrders() { return maxNoOrders; }
    public void setMaxNoOrders(int maxNoOrders) { this.maxNoOrders = maxNoOrders; }
    public int getCurrentProcessingOrders() { return currentProcessingOrders; }
    public void setCurrentProcessingOrders(int currentProcessingOrders) { this.currentProcessingOrders = currentProcessingOrders; }
    public List<MenuItem> getMenu() { return menu; }

    public boolean hasCapacity() { return currentProcessingOrders < maxNoOrders; }
    public void incrementProcessing() { this.currentProcessingOrders++; }
    public void decrementProcessing() { if (this.currentProcessingOrders > 0) this.currentProcessingOrders--; }
}
