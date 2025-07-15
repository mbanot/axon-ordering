package com.example.orderservice.saga;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.modelling.saga.EndSaga;
import org.axonframework.modelling.saga.SagaEventHandler;
import org.axonframework.modelling.saga.StartSaga;
import org.axonframework.modelling.saga.SagaLifecycle;
import org.axonframework.spring.stereotype.Saga;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Saga
@ProcessingGroup("orderProcessor")
public class OrderSaga {
    private static final Logger log = LoggerFactory.getLogger(OrderSaga.class);

    @Autowired
    private transient CommandGateway commandGateway;

    private String orderId;
    private String sku;
    private int quantity;
    private double price;
    private String customerId;

    @StartSaga
    @SagaEventHandler(associationProperty = "orderId")
    public void on(OrderEvents.OrderPlacedEvent event) {
        this.orderId = event.getOrderId();
        this.sku = event.getSku();
        this.quantity = event.getQuantity();
        this.price = event.getPrice();
        this.customerId = event.getCustomerId();
        log.info("ORDER PLACED EVENT ::: sku {} and orderId {}", sku, orderId);
        SagaLifecycle.associateWith("orderId", orderId);
        commandGateway.send(new OrderCommands.ReserveInventoryCommand(orderId, sku, quantity));
    }

    @SagaEventHandler(associationProperty = "orderId")
    public void on(OrderEvents.InventoryReservedEvent event) {
        log.info("ORDER RESERVED EVENT ::: sku {} and orderId {} and price {}", sku, orderId, price);
        String paymentId = UUID.randomUUID().toString();
        SagaLifecycle.associateWith("paymentId", paymentId);
        log.info("paymentId : {}", paymentId);
        commandGateway.send(new OrderCommands.ProcessPaymentCommand(paymentId, orderId, price, customerId));
    }

    @SagaEventHandler(associationProperty = "paymentId")
    public void on(OrderEvents.PaymentProcessedEvent event) {
        log.info("ORDER PAYMENT PROCESSED EVENT ::: sku {} and orderId {} and paymentId {}", sku, orderId, event.getPaymentId());
        String shippingId = UUID.randomUUID().toString();
        SagaLifecycle.associateWith("shippingId", shippingId);
        commandGateway.send(new OrderCommands.ShipOrderCommand(shippingId, orderId));
    }

    @SagaEventHandler(associationProperty = "shippingId")
    @EndSaga
    public void on(OrderEvents.ShippingCompletedEvent event) {
        log.info("ORDER SHIPPED EVENT ::: sku {} and orderId {} and shippingId {}", sku, orderId, event.getShippingId());
        SagaLifecycle.end();
        // Order completed successfully
    }

    @SagaEventHandler(associationProperty = "orderId")
    @EndSaga
    public void on(OrderEvents.OrderFailedEvent event) {
        log.info("ORDER FAILED EVENT ::: sku {} and orderId {}", sku, orderId);

        // Compensate based on which step failed
        if (event.getReason().contains("inventory")) {
            commandGateway.send(new OrderCommands.UnreserveInventoryCommand(orderId, event.getReason()));
        } else if (event.getReason().contains("payment")) {
            commandGateway.send(new OrderCommands.RefundPaymentCommand(orderId, event.getReason()));
        } else if (event.getReason().contains("shipping")) {
            commandGateway.send(new OrderCommands.CancelShippingCommand(orderId, event.getReason()));
        }
        SagaLifecycle.end();
    }
} 