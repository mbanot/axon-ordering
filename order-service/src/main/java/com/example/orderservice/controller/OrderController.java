package com.example.orderservice.controller;

import com.example.common.commands.OrderCommands;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;


import java.util.UUID;
import com.example.orderservice.projection.OrderViewRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private CommandGateway commandGateway;

    @Autowired
    private OrderViewRepository orderViewRepository;

    @PostMapping
    public Mono<ResponseEntity<String>> placeOrder(@RequestBody PlaceOrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        OrderCommands.PlaceOrderCommand cmd = new OrderCommands.PlaceOrderCommand(
                orderId, request.getSku(), request.getQuantity(), request.getPrice(), request.getCustomerId()
        );
        return Mono.fromFuture(commandGateway.send(cmd))
                .thenReturn(ResponseEntity.ok(orderId));
    }

    @GetMapping("/status/{orderId}")
    public Mono<ResponseEntity<?>> getOrderStatus(@PathVariable("orderId") String orderId) {
        return Mono.fromCallable(() -> orderViewRepository.findById(orderId))
            .map(opt -> opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()));
    }

    public static class PlaceOrderRequest {
        private String sku;
        private int quantity;
        private double price;
        private String customerId;
        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public String getCustomerId() { return customerId; }
        public void setCustomerId(String customerId) { this.customerId = customerId; }
    }
} 