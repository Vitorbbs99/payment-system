package com.example.paymentbarber.repository;

import com.example.paymentbarber.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentsRepository extends JpaRepository<Payments, String> {
}
