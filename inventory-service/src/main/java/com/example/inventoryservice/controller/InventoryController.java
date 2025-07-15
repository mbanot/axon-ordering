package com.example.inventoryservice.controller;

import com.example.inventoryservice.command.AddInventoryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import com.example.inventoryservice.projection.InventoryViewRepository;
import org.axonframework.commandhandling.CommandExecutionException;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private InventoryViewRepository inventoryViewRepository;

    @PostMapping
    public Mono<ResponseEntity<String>> addInventory(@RequestBody AddInventoryRequest request) {
        AddInventoryCommand cmd = new AddInventoryCommand(request.getSku(), request.getQuantity(), request.getPrice());
        return Mono.fromFuture(commandGateway.send(cmd))
            .map(result -> ResponseEntity.status(201).body("Inventory added for SKU: " + request.getSku()))
            .onErrorResume(CommandExecutionException.class, ex -> {
                if (ex.getMessage() != null && ex.getMessage().contains("OUT_OF_RANGE")) {
                    return Mono.just(ResponseEntity.status(409).body("Inventory for SKU already exists: " + request.getSku()));
                }
                return Mono.just(ResponseEntity.status(500).body("Command execution error: " + ex.getMessage()));
            })
            .onErrorResume(ex -> Mono.just(ResponseEntity.status(500).body("Error: " + ex.getMessage())));
    }

    @GetMapping("/{sku}")
    public Mono<ResponseEntity<?>> getInventory(@PathVariable("sku") String sku) {
        return Mono.fromCallable(() -> inventoryViewRepository.findById(sku))
            .map(opt -> opt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build()));
    }

    public static class AddInventoryRequest {
        private String sku;
        private int quantity;
        private double price;
        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }
} 