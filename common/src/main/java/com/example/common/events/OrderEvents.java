package com.example.common.events;

import java.io.Serializable;

public class OrderEvents {
    public static class OrderPlacedEvent implements Serializable {
        private final String orderId;
        private final String sku;
        private final int quantity;
        private final double price;
        private final String customerId;
        public OrderPlacedEvent(String orderId, String sku, int quantity, double price, String customerId) {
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
    public static class InventoryReservedEvent implements Serializable {
        private final String orderId;
        private final String sku;
        private final int quantity;
        public InventoryReservedEvent(String orderId, String sku, int quantity) {
            this.orderId = orderId;
            this.sku = sku;
            this.quantity = quantity;
        }
        public String getOrderId() { return orderId; }
        public String getSku() { return sku; }
        public int getQuantity() { return quantity; }
    }
    public static class PaymentProcessedEvent implements Serializable {
        private final String paymentId;
        private final String orderId;
        public PaymentProcessedEvent(String paymentId, String orderId) {
            this.paymentId = paymentId;
            this.orderId = orderId;
        }
        public String getOrderId() { return orderId; }
        public String getPaymentId() { return paymentId; }
    }
    public static class ShippingCompletedEvent implements Serializable {
        private final String shippingId;
        private final String orderId;
        public ShippingCompletedEvent(String shippingId, String orderId) {
            this.shippingId = shippingId;
            this.orderId = orderId;
        }
        public String getShippingId() { return shippingId; }
        public String getOrderId() { return orderId; }
    }
    public static class OrderFailedEvent implements Serializable {
        private final String orderId;
        private final String reason;
        public OrderFailedEvent(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
    public static class InventoryUnreservedEvent implements Serializable {
        private final String orderId;
        private final String sku;
        private final int quantity;
        private final String reason;
        public InventoryUnreservedEvent(String orderId, String sku, int quantity, String reason) {
            this.orderId = orderId;
            this.sku = sku;
            this.quantity = quantity;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getSku() { return sku; }
        public int getQuantity() { return quantity; }
        public String getReason() { return reason; }
    }
    public static class PaymentRefundedEvent implements Serializable {
        private final String orderId;
        private final String reason;
        public PaymentRefundedEvent(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
    public static class ShippingCancelledEvent implements Serializable {
        private final String orderId;
        private final String reason;
        public ShippingCancelledEvent(String orderId, String reason) {
            this.orderId = orderId;
            this.reason = reason;
        }
        public String getOrderId() { return orderId; }
        public String getReason() { return reason; }
    }
} 