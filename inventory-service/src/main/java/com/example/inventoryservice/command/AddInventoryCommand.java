package com.example.inventoryservice.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class AddInventoryCommand {
    @TargetAggregateIdentifier
    private final String sku;
    private final int quantity;
    private final double price;
    public AddInventoryCommand(String sku, int quantity, double price) {
        this.sku = sku;
        this.quantity = quantity;
        this.price = price;
    }
    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
} 