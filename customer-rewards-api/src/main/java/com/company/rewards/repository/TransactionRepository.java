package com.company.rewards.repository;

import com.company.rewards.entity.Transaction;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TransactionRepository {

    private final List<Transaction> transactions = new ArrayList<>();

    
    @PostConstruct
    public void loadTransactions() {

        transactions.add(new Transaction(1L, 101L, "John", 120, LocalDate.now().minusMonths(2)));
        transactions.add(new Transaction(2L, 101L, "John", 75, LocalDate.now().minusMonths(1)));
        transactions.add(new Transaction(3L, 102L, "David", 180, LocalDate.now()));
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }
}
