package com.example.demo.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repositories.IRSMedExpenseRepository;

@Service
public class IRSMedExpenseService {
    private IRSMedExpenseRepository ir;

    public IRSMedExpenseService(IRSMedExpenseRepository ir) {
        super();
        this.ir = ir;
    }

    @Transactional
    public boolean validExpense(String expense) {
        return !this.ir.findById(expense).isEmpty();
    }
}