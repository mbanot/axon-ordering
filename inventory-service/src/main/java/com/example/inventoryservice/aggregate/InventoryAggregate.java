package com.example.inventoryservice.aggregate;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import com.example.inventoryservice.command.AddInventoryCommand;
import com.example.inventoryservice.event.InventoryAddedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@ProcessingGroup("inventoryProcessor")
public class InventoryAggregate {
    private static final Logger log = LoggerFactory.getLogger(InventoryAggregate.class);
    @AggregateIdentifier
    private String sku;
    private int quantity;
    private int reserved;
    private double price;

    public InventoryAggregate() {}

    @CommandHandler
    public void handle(OrderCommands.ReserveInventoryCommand cmd) {
        log.info("InventoryAggregate handle ReserveInventoryCommand for SKU {}", cmd.getSku());
        log.info("Quantity = {}, reserved = {}, result = {}", quantity, reserved, (quantity - reserved < cmd.getQuantity()));
        if (quantity - reserved < cmd.getQuantity()) {
            apply(new OrderEvents.OrderFailedEvent(cmd.getOrderId(), "Not enough stock for SKU: " + cmd.getSku()));
            return;
        }
        apply(new OrderEvents.InventoryReservedEvent(cmd.getOrderId(), this.sku, cmd.getQuantity()));

//        log.info("Not enough stock for SKU: {}", cmd.getSku());
//        log.info("InventoryReservedEvent sent {}", cmd.getOrderId());

    }

    @EventSourcingHandler
    public void on(OrderEvents.InventoryReservedEvent event) {
        // reserved is already incremented in command handler
        this.reserved += event.getQuantity();
    }

    @CommandHandler
    public InventoryAggregate(AddInventoryCommand cmd) {
        log.info("[Notification] Adding inventory: {}", cmd.getSku());
        apply(new InventoryAddedEvent(cmd.getSku(), cmd.getQuantity(), cmd.getPrice()));
    }

    @EventSourcingHandler
    public void on(InventoryAddedEvent event) {
        this.sku = event.getSku();
        this.quantity = event.getQuantity();
        this.price = event.getPrice();
        this.reserved = 0;
    }

    @CommandHandler
    public void handle(OrderCommands.UnreserveInventoryCommand cmd) {
        apply(new OrderEvents.InventoryUnreservedEvent(cmd.getOrderId(), this.sku, 1, cmd.getReason()));
        if (reserved > 0) reserved--;
    }

    @EventSourcingHandler
    public void on(OrderEvents.InventoryUnreservedEvent event) {
        if (reserved > event.getQuantity()) reserved -= event.getQuantity();
    }

    // Add command/event handlers for adding inventory
} 