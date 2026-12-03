package com.example.BankApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BankApp.Entity.TransactionModel;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<TransactionModel, Long> {

    List<TransactionModel> findByAccountNumberOrderByTransactionDateDesc(
        String accountNumber
    );
}
