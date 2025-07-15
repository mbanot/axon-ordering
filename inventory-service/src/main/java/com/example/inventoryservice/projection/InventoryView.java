package com.example.inventoryservice.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class InventoryView {
    @Id
    private String sku;
    private int quantity;
    private int reserved;
    private double price;

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public int getReserved() { return reserved; }
    public void setReserved(int reserved) { this.reserved = reserved; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
} 