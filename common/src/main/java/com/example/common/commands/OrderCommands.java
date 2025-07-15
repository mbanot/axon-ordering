package com.example.common.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.axonframework.modelling.command.TargetAggregateVersion;

import java.util.Objects;

public class OrderCommands {
    public static class PlaceOrderCommand {
        @TargetAggregateIdentifier
        private final String orderId;
        private final String sku;
        private final int quantity;
        private final double price;
        private final String customerId;
        public PlaceOrderCommand(String orderId, String sku, int quantity, double price, String customerId) {
            this.orderId = orderId;
            this.sku = sku;
            this.quantity = quantity;
            this.price = price;
            this.customerId = customerId;
        }
        public String getOrderId() { return orderId; }
        public String getSku() { return sku; }
        public int getQuantity() { return quantity; }
        public double getPrice() { return price; }
        public String getCustomerId() { return customerId; }
    }
    public static class ReserveInventoryCommand {
        private final String orderId;
        @TargetAggregateIdentifier
        private final String sku;
        private final int quantity;
        public ReserveInventoryCommand(String orderId, String sku, int quantity) {
            this.orderId = orderId;
            this.sku = sku;
            this.quantity = quantity;
        }
        public String getOrderId() { return orderId; }
        public String getSku() { return sku; }
        public int getQuantity() { return quantity; }
    }
    public static class ProcessPaymentCommand {
        @TargetAggregateIdentifier
        private final String paymentId;
        private final String orderId;
        private final double amount;
        private final String customerId;
        public ProcessPaymentCommand(String paymentId, String orderId, double amount, String customerId) {
            this.paymentId = paymentId;
            this.orderId = orderId;
            this.amount = amount;
            this.customerId = customerId;
        }
        public String getPaymentId() { return paymentId; }
        public String getOrderId() { return orderId; }
        public double getAmount() { return amount; }
        public String getCustomerId() { return customerId; }
    }
    public static class ShipOrderCommand {
        @TargetAggregateIdentifier
        private final String shippingId;
        private final String orderId;
        public ShipOrderCommand(String shippingId, String orderId) {
            this.shippingId = shippingId;
            this.orderId = orderId;
        }
        public String getShippingId() { return shippingId; }
        public String getOrderId() { return orderId; }
    }
    public static class FailOrderCommand {
        @TargetAggregateIdentifier
        private final String orderId;
        private final String reason;
        public FailOrderCommand(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
    public static class UnreserveInventoryCommand {
        @TargetAggregateIdentifier
        private final String orderId;
        private final String reason;
        public UnreserveInventoryCommand(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
    public static class RefundPaymentCommand {
        @TargetAggregateIdentifier
        private final String orderId;
        private final String reason;
        public RefundPaymentCommand(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
    public static class CancelShippingCommand {
        @TargetAggregateIdentifier
        private final String orderId;
        private final String reason;
        public CancelShippingCommand(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
} 