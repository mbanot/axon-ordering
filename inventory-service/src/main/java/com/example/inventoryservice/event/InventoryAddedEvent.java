package com.example.inventoryservice.event;


public class InventoryAddedEvent {
    private String sku;
    private int quantity;
    private double price;
    public InventoryAddedEvent(){};
    public InventoryAddedEvent(String sku, int quantity, double price) {
        this.sku = sku;
        this.quantity = quantity;
        this.price = price;
    }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
} 