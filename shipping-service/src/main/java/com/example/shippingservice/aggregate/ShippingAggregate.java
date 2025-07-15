package com.example.shippingservice.aggregate;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@ProcessingGroup("shippingProcessor")
public class ShippingAggregate {
    @AggregateIdentifier
    private String shippingId;
    private String orderId;
    private String status;

    public ShippingAggregate() {}

    @CommandHandler
    public ShippingAggregate(OrderCommands.ShipOrderCommand cmd) {
        // Simulate shipping
        apply(new OrderEvents.ShippingCompletedEvent(cmd.getShippingId(), cmd.getOrderId()));
    }

    @EventSourcingHandler
    public void on(OrderEvents.ShippingCompletedEvent event) {
        this.shippingId = event.getShippingId();
        this.orderId = event.getOrderId();
        this.status = "SHIPPED";
    }

    @CommandHandler
    public void handle(OrderCommands.CancelShippingCommand cmd) {
        apply(new OrderEvents.ShippingCancelledEvent(cmd.getOrderId(), cmd.getReason()));
    }

    @EventSourcingHandler
    public void on(OrderEvents.ShippingCancelledEvent event) {
        this.status = "CANCELLED";
    }

    // Add more command/event handlers for compensation if needed
} 