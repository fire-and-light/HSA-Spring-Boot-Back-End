package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.Transaction;
import com.example.demo.repositories.TransactionRepository;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TransactionService {
    private final TransactionRepository tr;
    private final IRSMedExpenseService is;

    public TransactionService(TransactionRepository transactionRepository, IRSMedExpenseService is) {
        this.tr = transactionRepository;
        this.is = is;
    }

    @Transactional
    public List<Transaction> getTransactionsByEmail(String email) {
        Optional<List<Transaction>> transactions = tr.findByEmail(email);

        if (transactions.isEmpty()) {
            return List.of();
            
        } else {
            return transactions.get();
        }
    }

    @Transactional
    public String createTransaction(Transaction transaction) {        
        if (this.is.validExpense(transaction.getExpense()) || transaction.getExpense().equals("Fund")) {
            tr.save(transaction);
            return "Transaction created successfully";

        } else {
            return "Invalid purchase";
        }
    }
}
