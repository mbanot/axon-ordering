package com.example.notificationservice.handler;

import com.example.common.events.OrderEvents;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@ProcessingGroup("notificationProcessor")
public class NotificationEventHandler {
    @EventHandler
    public void on(OrderEvents.OrderPlacedEvent event) {
        System.out.println("[Notification] Order placed: " + event.getOrderId());
    }

    @EventHandler
    public void on(OrderEvents.InventoryReservedEvent event) {
        System.out.println("[Notification] Inventory reserved for order: " + event.getOrderId());
    }

    @EventHandler
    public void on(OrderEvents.PaymentProcessedEvent event) {
        System.out.println("[Notification] Payment processed for order: " + event.getOrderId());
    }

    @EventHandler
    public void on(OrderEvents.ShippingCompletedEvent event) {
        System.out.println("[Notification] Shipping completed for order: " + event.getOrderId());
    }

    @EventHandler
    public void on(OrderEvents.OrderFailedEvent event) {
        System.out.println("[Notification] Order failed: " + event.getOrderId() + ", reason: " + event.getReason());
    }
} 