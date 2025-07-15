package com.example.orderservice.projection;

import com.example.common.events.OrderEvents;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ProcessingGroup("orderProcessor")
public class OrderProjection {
    @Autowired
    private OrderViewRepository repository;

    @EventHandler
    @Transactional
    public void on(OrderEvents.OrderPlacedEvent event) {
        OrderView view = new OrderView();
        view.setOrderId(event.getOrderId());
        view.setSku(event.getSku());
        view.setQuantity(event.getQuantity());
        view.setPrice(event.getPrice());
        view.setCustomerId(event.getCustomerId());
        view.setStatus("PLACED");
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.InventoryReservedEvent event) {
        repository.findById(event.getOrderId()).ifPresent(view -> {
            view.setStatus("RESERVED");
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.ShippingCompletedEvent event) {
        repository.findById(event.getOrderId()).ifPresent(view -> {
            view.setStatus("SHIPPED");
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.OrderFailedEvent event) {
        repository.findById(event.getOrderId()).ifPresent(view -> {
            view.setStatus("FAILED: " + event.getReason());
            repository.save(view);
        });
    }
} 