package com.example.orderservice.aggregate;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private String sku;
    private int quantity;
    private double price;
    private String customerId;
    private String status;

    public OrderAggregate() {}

    @CommandHandler
    public OrderAggregate(OrderCommands.PlaceOrderCommand cmd) {
        apply(new OrderEvents.OrderPlacedEvent(cmd.getOrderId(), cmd.getSku(), cmd.getQuantity(), cmd.getPrice(), cmd.getCustomerId()));
    }

    @EventSourcingHandler
    public void on(OrderEvents.OrderPlacedEvent event) {
        this.orderId = event.getOrderId();
        this.sku = event.getSku();
        this.quantity = event.getQuantity();
        this.price = event.getPrice();
        this.customerId = event.getCustomerId();
        this.status = "PLACED";
    }
    // Add more command/event handlers for saga steps as needed
}