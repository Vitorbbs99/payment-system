package com.example.paymentbarber.repository;

import com.example.paymentbarber.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentsRepository extends JpaRepository<Payments, String> {

    Optional<Payments> findByStripeID(String stripe_id);
}
