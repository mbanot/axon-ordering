package com.example.paymentservice.projection;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PaymentViewRepository extends JpaRepository<PaymentView, String> {
    Optional<PaymentView> findByOrderId(String orderId);
} 