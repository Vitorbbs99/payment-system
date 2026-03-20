package com.example.paymentbarber.service.payment;

import com.example.paymentbarber.entity.Payments;
import com.example.paymentbarber.repository.PaymentsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoadPayment {

    private final PaymentsRepository paymentsRepository;

    public Payments loadPayment(String paymentId) {
        return paymentsRepository
                .findByStripeID(paymentId)
                .orElseThrow(() -> new RuntimeException(paymentId));
    }

}
