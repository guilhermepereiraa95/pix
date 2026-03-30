package com.backend.pix.infrastructure.adapters.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.pix.application.mapper.PixPaymentMapper;
import com.backend.pix.domain.ports.in.PixPaymentInputPort;
import com.backend.pix.infrastructure.adapters.in.web.dto.PixPaymentRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
@Tag(name = "PIX Payments", description = "API for processing PIX payments")
@Slf4j
public class PixPaymentController {

    private final PixPaymentInputPort useCase;
    private final PixPaymentMapper mapper;

    @PostMapping
    @Operation(
        summary = "Create new PIX payment",
        description = "Submits a PIX payment request for asynchronous processing"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "202",
            description = "Payment accepted and queued for processing",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Validation error in request data",
            content = @Content(mediaType = "application/json")
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Internal server error",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<Void> createPayment(
        @RequestBody @Valid PixPaymentRequest request
    ) {
        log.info("Received payment request: amount={}, pixKey={}", 
            request.amount(), request.pixKey());
        
        // Convert DTO to Domain Model and execute the use case
        useCase.execute(mapper.toDomain(request));

        // Return 202 Accepted (Asynchronous processing via Outbox)
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}