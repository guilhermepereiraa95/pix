package com.backend.pix.infrastructure.adapters.out.database;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.backend.pix.application.model.PixPaymentModel;
import com.backend.pix.domain.ports.out.PixPaymentRepositoryPort;
import com.backend.pix.infrastructure.adapters.out.database.entity.PaymentEntity;
import com.backend.pix.infrastructure.adapters.out.database.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class PixPaymentAdapter implements PixPaymentRepositoryPort {

    private final PaymentRepository repository;

    @Override
    public void save(PixPaymentModel payment) {
        log.debug("Saving payment to database: {}", payment.getId());
        
        PaymentEntity paymentEntity = PaymentEntity.builder()
                .id(payment.getId())
                .pixKey(payment.getPixKey())
                .amount(payment.getAmount())
                .description(payment.getDescription())
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();
                
        repository.save(paymentEntity);
        log.debug("Payment saved successfully: {}", payment.getId());
    }
}