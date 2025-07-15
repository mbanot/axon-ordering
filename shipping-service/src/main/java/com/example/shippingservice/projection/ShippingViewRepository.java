package com.example.shippingservice.projection;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ShippingViewRepository extends JpaRepository<ShippingView, String> {
    Optional<ShippingView> findByOrderId(String orderId);
} 