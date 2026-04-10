package com.mcart.payment.dto;

public record ChargeResponse(
        String status,
        String paymentId
) {
}

