package com.mcart.payment.service;

import com.mcart.payment.dto.ChargeRequest;
import com.mcart.payment.dto.ChargeResponse;
import com.mcart.payment.entity.PaymentEntity;
import com.mcart.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final Random random = new Random();

    @Value("${payment.mock.mode:success}")
    private String mode;

    @Value("${payment.mock.delay-ms:0}")
    private long delayMs;

    public ChargeResponse charge(ChargeRequest req) {
        if (delayMs > 0) {
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        String m = mode == null ? "success" : mode.trim().toLowerCase(Locale.ROOT);
        String status = switch (m) {
            case "success" -> "SUCCESS";
            case "fail" -> "FAILED";
            case "random" -> random.nextBoolean() ? "SUCCESS" : "FAILED";
            default -> "SUCCESS";
        };

        PaymentEntity entity = new PaymentEntity();
        entity.setOrderId(req.orderId().trim());
        entity.setAmount(req.amount());
        entity.setStatus(status);
        entity.setCreatedAt(Instant.now());

        PaymentEntity saved = paymentRepository.save(entity);
        log.info("Charge recorded orderRef={} amountMinor={} status={} paymentId={}",
                saved.getOrderId(), saved.getAmount(), saved.getStatus(), saved.getPaymentId());
        return new ChargeResponse(saved.getStatus(), saved.getPaymentId().toString());
    }
}

