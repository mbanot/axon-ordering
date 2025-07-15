package com.example.inventoryservice.projection;

import com.example.inventoryservice.event.InventoryAddedEvent;
import com.example.common.events.OrderEvents;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class InventoryProjection {
    @Autowired
    private InventoryViewRepository repository;

    @EventHandler
    @Transactional
    public void on(InventoryAddedEvent event) {
        InventoryView view = new InventoryView();
        view.setSku(event.getSku());
        view.setQuantity(event.getQuantity());
        view.setReserved(0);
        view.setPrice(event.getPrice());
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.InventoryReservedEvent event) {
        repository.findById(event.getSku()).ifPresent(view -> {
            view.setReserved(view.getReserved() + event.getQuantity());
            repository.save(view);
        });
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.InventoryUnreservedEvent event) {
        repository.findById(event.getSku()).ifPresent(view -> {
            int newReserved = view.getReserved() - event.getQuantity();
            view.setReserved(Math.max(0, newReserved));
            repository.save(view);
        });
    }
} 