package com.example.paymentservice.controller;

import com.example.common.commands.OrderCommands;
import com.example.paymentservice.projection.PaymentViewRepository;
import com.example.paymentservice.projection.PaymentView;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private CommandGateway commandGateway;

    @Autowired
    private PaymentViewRepository paymentViewRepository;

    @PostMapping("/process")
    public Mono<ResponseEntity<String>> processPayment(@RequestBody ProcessPaymentRequest request) {
        OrderCommands.ProcessPaymentCommand cmd = new OrderCommands.ProcessPaymentCommand(
                UUID.randomUUID().toString(), request.getOrderId(), request.getAmount(), request.getCustomerId()
        );
        return Mono.fromFuture(commandGateway.send(cmd))
                .thenReturn(ResponseEntity.ok("Payment processed for order: " + request.getOrderId()));
    }

    @GetMapping("/by-order/{orderId}")
    public Mono<ResponseEntity<?>> getPaymentByOrderId(@PathVariable("orderId") String orderId) {
        return Mono.fromCallable(() -> paymentViewRepository.findByOrderId(orderId))
            .map(opt -> opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()));
    }

    public static class ProcessPaymentRequest {
        private String orderId;
        private double amount;
        private String customerId;
        public String getOrderId() { return orderId; }
        public void setOrderId(String orderId) { this.orderId = orderId; }
        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }
        public String getCustomerId() { return customerId; }
        public void setCustomerId(String customerId) { this.customerId = customerId; }
    }
} 