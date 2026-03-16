package com.example.paymentbarber.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull
    private Long amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String cardNumber;

    @NotBlank
    private String cardExpMonth;

    @NotBlank
    private String cardExpYear;

    @NotBlank
    private String cardCvc;

    private String description;
}