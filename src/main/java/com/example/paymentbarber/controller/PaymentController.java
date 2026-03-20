package com.example.paymentbarber.controller;

import com.example.paymentbarber.dto.PaymentRequest;
import com.example.paymentbarber.dto.PaymentResponse;
import com.example.paymentbarber.service.payment.PaymentsService;
import com.stripe.exception.StripeException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentsService paymentsService;

    @PostMapping("/checkout")
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody @Valid PaymentRequest request) throws StripeException {
        return ResponseEntity.ok(paymentsService.createPaymentIntent(request));
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleStripeWebhook (
            @RequestBody String payload,
            @RequestHeader("Stripe-Signature") String sigHeader
    ) {
        try {
            paymentsService.processWebhook(payload, sigHeader);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("WebHook error");
        }
    }
}
