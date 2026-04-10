package com.mcart.payment.controller;

import com.mcart.payment.dto.ChargeRequest;
import com.mcart.payment.dto.ChargeResponse;
import com.mcart.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/charge")
    public ResponseEntity<ChargeResponse> charge(@Valid @RequestBody ChargeRequest req) {
        return ResponseEntity.ok(paymentService.charge(req));
    }
}
