package com.backend.pix.application.model;

import java.math.BigDecimal;
import java.util.UUID;

import com.backend.pix.application.exception.InvalidPaymentException;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class PixPaymentModel {
    private final UUID id;
    private final UUID pixKey;
    private final BigDecimal amount;
    private final String description;
    private final String status; // PENDING, COMPLETED, FAILED

    public void validate() {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentException("Payment amount must be greater than zero");
        }
    }
}