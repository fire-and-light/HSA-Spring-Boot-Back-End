package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.Payment;
import com.example.demo.repositories.PaymentRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {
    private PaymentRepository pr;

    public PaymentService(PaymentRepository pr) {
        super();
        this.pr = pr;
    }

    @Transactional
    public List<Payment> getPaymentsByEmail(String email) {
        Optional<List<Payment>> payments = this.pr.findByEmail(email);

        if (payments.isEmpty()) {
            return List.of();

        } else {
            return payments.get();
        }
    }

    @Transactional
    public String addPayment(Payment payment) {
        this.pr.save(payment);
        return "Payment added";
    }
}