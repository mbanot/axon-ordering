package com.example.inventoryservice.projection;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryViewRepository extends JpaRepository<InventoryView, String> {
} 