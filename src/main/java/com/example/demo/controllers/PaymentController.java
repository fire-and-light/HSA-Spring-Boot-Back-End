package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Payment;
import com.example.demo.services.PaymentService;

@RestController 
@CrossOrigin
public class PaymentController {
    private final PaymentService ps;

    public PaymentController(PaymentService ps) {
        this.ps = ps;
    }

    @PostMapping("/payments")
    public String addPayment(@RequestBody Payment payment) {
        return ps.addPayment(payment);
    }

    @GetMapping("/payments/{email}")
    public List<Payment> getPaymentsByEmail(@PathVariable String email) {
        return ps.getPaymentsByEmail(email);
    }
}
