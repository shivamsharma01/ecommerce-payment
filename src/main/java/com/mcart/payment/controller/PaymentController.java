package com.mcart.payment.controller;

import com.mcart.payment.dto.ChargeRequest;
import com.mcart.payment.dto.ChargeResponse;
import com.mcart.payment.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.mcart.payment.config.OpenApiConfig.BEARER_JWT;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Tag(name = "Payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/charge")
    @Operation(summary = "Mock charge for an order")
    @SecurityRequirement(name = BEARER_JWT)
    public ResponseEntity<ChargeResponse> charge(@Valid @RequestBody ChargeRequest req) {
        return ResponseEntity.ok(paymentService.charge(req));
    }
}

