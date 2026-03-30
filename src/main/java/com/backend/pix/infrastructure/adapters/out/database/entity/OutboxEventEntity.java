package com.backend.pix.infrastructure.adapters.out.database.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "outbox_events")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class OutboxEventEntity {
    @Id
    private UUID id;

    private UUID aggregateId; // The PIX Payment ID
    private String type;      // E.g: "PIX_CREATED"

    @Column(columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private String payload;

    private LocalDateTime createdAt;
    private LocalDateTime processedAt;
    private int retryCount;
}