package com.example.paymentservice.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PaymentView {
    @Id
    private String paymentId;
    private String orderId;
    private String status;
    private String reason;

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
} 