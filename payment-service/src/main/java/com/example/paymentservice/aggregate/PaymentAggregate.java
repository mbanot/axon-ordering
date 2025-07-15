package com.example.paymentservice.aggregate;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateCreationPolicy;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.CreationPolicy;
import org.axonframework.spring.stereotype.Aggregate;
import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Slf4j
@Aggregate
@ProcessingGroup("paymentProcessor")
public class PaymentAggregate {
    @AggregateIdentifier
    private String paymentId;
    private String orderId;
    private double amount;
    private String customerId;
    private String status;

    public PaymentAggregate() {}

    @CommandHandler
    public PaymentAggregate(OrderCommands.ProcessPaymentCommand cmd) {
        // This is only for creation
        log.info("ProcessPaymentCommand constructor for orderId {}", cmd.getOrderId());
        apply(new OrderEvents.PaymentProcessedEvent(cmd.getPaymentId(), cmd.getOrderId()));
    }

    @EventSourcingHandler
    public void on(OrderEvents.PaymentProcessedEvent event) {
        this.paymentId = event.getPaymentId();
        this.orderId = event.getOrderId();
        this.status = "PROCESSED";
    }

    @CommandHandler
    public void handle(OrderCommands.RefundPaymentCommand cmd) {
        apply(new OrderEvents.PaymentRefundedEvent(cmd.getOrderId(), cmd.getReason()));
    }

    @EventSourcingHandler
    public void on(OrderEvents.PaymentRefundedEvent event) {
        this.status = "REFUNDED";
    }

    // Add more command/event handlers for compensation if needed
} 