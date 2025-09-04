package com.example.foodorder.model;

import java.math.BigDecimal;

public class OrderItem {
    private String menuItemId;
    private String menuItemName;
    private int quantity;
    private BigDecimal pricePerUnit;

    public OrderItem() {}
    public OrderItem(String menuItemId, String menuItemName, int quantity, BigDecimal pricePerUnit) {
        this.menuItemId = menuItemId; this.menuItemName = menuItemName; this.quantity = quantity; this.pricePerUnit = pricePerUnit;
    }

    public String getMenuItemId() { return menuItemId; }
    public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }
    public String getMenuItemName() { return menuItemName; }
    public void setMenuItemName(String menuItemName) { this.menuItemName = menuItemName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(BigDecimal pricePerUnit) { this.pricePerUnit = pricePerUnit; }
}
