package com.example.shippingservice.projection;

import com.example.common.events.OrderEvents;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ShippingProjection {
    @Autowired
    private ShippingViewRepository repository;

    @EventHandler
    @Transactional
    public void on(OrderEvents.ShippingCompletedEvent event) {
        ShippingView view = new ShippingView();
        view.setShippingId(event.getShippingId());
        view.setOrderId(event.getOrderId());
        view.setStatus("SHIPPED");
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.ShippingCancelledEvent event) {
        repository.findByOrderId(event.getOrderId()).ifPresent(view -> {
            view.setStatus("CANCELLED");
            view.setReason(event.getReason());
            repository.save(view);
        });
    }
} 