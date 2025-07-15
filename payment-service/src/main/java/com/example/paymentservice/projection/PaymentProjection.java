package com.example.paymentservice.projection;

import com.example.common.events.OrderEvents;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PaymentProjection {
    @Autowired
    private PaymentViewRepository repository;

    @EventHandler
    @Transactional
    public void on(OrderEvents.PaymentProcessedEvent event) {
        PaymentView view = new PaymentView();
        view.setPaymentId(event.getPaymentId());
        view.setOrderId(event.getOrderId());
        view.setStatus("PROCESSED");
        repository.save(view);
    }

    @EventHandler
    @Transactional
    public void on(OrderEvents.PaymentRefundedEvent event) {
        repository.findByOrderId(event.getOrderId()).ifPresent(view -> {
            view.setStatus("REFUNDED");
            view.setReason(event.getReason());
            repository.save(view);
        });
    }
} 