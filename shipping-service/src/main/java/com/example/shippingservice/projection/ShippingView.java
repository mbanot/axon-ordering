package com.example.shippingservice.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ShippingView {
    @Id
    private String shippingId;
    private String orderId;
    private String status;
    private String reason;

    public String getShippingId() { return shippingId; }
    public void setShippingId(String shippingId) { this.shippingId = shippingId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
} 