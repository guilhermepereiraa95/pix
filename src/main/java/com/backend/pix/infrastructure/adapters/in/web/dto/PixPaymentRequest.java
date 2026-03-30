package com.backend.pix.infrastructure.adapters.in.web.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "PIX payment request")
public record PixPaymentRequest(
    
    @NotBlank(message = "PIX key is required")
    @Schema(
        description = "Beneficiary PIX key",
        example = "12345678901234567890123456789012",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    String pixKey,

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    @Schema(
        description = "Payment amount in Brazilian Reais",
        example = "100.50",
        minimum = "0.01",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    BigDecimal amount,

    @Schema(
        description = "Optional payment description",
        example = "Bill payment",
        requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    String description
) {}