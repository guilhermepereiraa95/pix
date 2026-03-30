package com.backend.pix.infrastructure.adapters.out.database;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.backend.pix.application.model.PixPaymentModel;
import com.backend.pix.domain.ports.out.PixPaymentNotificationPort;
import com.backend.pix.infrastructure.adapters.out.database.entity.OutboxEventEntity;
import com.backend.pix.infrastructure.adapters.out.database.repository.OutboxRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class PixOutboxAdapter implements PixPaymentNotificationPort {

    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void notifyPaymentCreated(PixPaymentModel payment) {
        try {
            String jsonPayload = objectMapper.writeValueAsString(payment);
            
            OutboxEventEntity outboxEvent = OutboxEventEntity.builder()
                    .id(UUID.randomUUID())
                    .aggregateId(payment.getId())
                    .type("PIX_PAYMENT_CREATED")
                    .payload(jsonPayload)
                    .createdAt(LocalDateTime.now())
                    .processedAt(null)
                    .retryCount(0)
                    .build();
            
            outboxRepository.save(outboxEvent);
            log.debug("Outbox event created for payment: {}", payment.getId());
        } catch (Exception e) {
            log.error("Error serializing event payload: {}", payment.getId(), e);
            throw new RuntimeException("Error creating Outbox event", e);
        }
    }
}
    