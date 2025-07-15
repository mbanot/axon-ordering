package com.example.shippingservice.controller;

import com.example.common.commands.OrderCommands;
import com.example.shippingservice.projection.ShippingViewRepository;
import com.example.shippingservice.projection.ShippingView;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/shipping")
public class ShippingController {
    @Autowired
    private CommandGateway commandGateway;

    @Autowired
    private ShippingViewRepository shippingViewRepository;

    @PostMapping("/ship")
    public Mono<ResponseEntity<String>> shipOrder(@RequestBody ShipOrderRequest request) {
        OrderCommands.ShipOrderCommand cmd = new OrderCommands.ShipOrderCommand(UUID.randomUUID().toString(), request.getOrderId());
        return Mono.fromFuture(commandGateway.send(cmd))
                .thenReturn(ResponseEntity.ok("Order shipped: " + request.getOrderId()));
    }

    @GetMapping("/by-order/{orderId}")
    public Mono<ResponseEntity<?>> getShippingByOrderId(@PathVariable("orderId") String orderId) {
        return Mono.fromCallable(() -> shippingViewRepository.findByOrderId(orderId))
            .map(opt -> opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()));
    }

    public static class ShipOrderRequest {
        private String orderId;
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }
    }
} 