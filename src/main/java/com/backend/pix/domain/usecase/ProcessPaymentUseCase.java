package com.backend.pix.domain.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.pix.application.model.PixPaymentModel;
import com.backend.pix.domain.ports.in.PixPaymentInputPort;
import com.backend.pix.domain.ports.out.PixPaymentNotificationPort;
import com.backend.pix.domain.ports.out.PixPaymentRepositoryPort;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProcessPaymentUseCase implements PixPaymentInputPort {

    private final PixPaymentRepositoryPort repository;
    private final PixPaymentNotificationPort notification;

    @Override
    @Transactional
    public void execute(PixPaymentModel payment) {
        log.info("Starting payment processing: id={}, value={}", payment.getId(), payment.getAmount());
        
        try {
            // 1. Business Rule Validation (Domain)
            log.debug("Validating payment: {}", payment.getId());
            payment.validate();

            // 2. Payment Persistence (Output Port)
            log.debug("Saving payment to database: {}", payment.getId());
            repository.save(payment);

            // 3. Outbox Event Registration (Output Port)
            log.debug("Creating Outbox event for payment: {}", payment.getId());
            notification.notifyPaymentCreated(payment);
            
            log.info("Payment processed successfully: {}", payment.getId());
        } catch (Exception e) {
            log.error("Error processing payment: {}", payment.getId(), e);
            throw e;
        }
    }
}