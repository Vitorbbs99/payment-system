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

    private String name;

    private String description;
}