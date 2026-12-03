package com.example.BankApp.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BankApp.Entity.TransactionModel;
import com.example.BankApp.Repository.TransactionRepository;


@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public void saveTransaction(String accountNumber,
                                String type,
                                double amount) {

        TransactionModel transaction = new TransactionModel();

        transaction.setAccountNumber(accountNumber);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setStatus("SUCCESS");

        transactionRepository.save(transaction);
    }

    public List<TransactionModel> getTransactions(String accountNumber) {

        return transactionRepository
                .findByAccountNumberOrderByTransactionDateDesc(accountNumber);
    }
    
    public void saveFailedTransaction(String accountNumber, String type, double amount) {

        TransactionModel transaction = new TransactionModel();

        transaction.setAccountNumber(accountNumber);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setStatus("FAILED");

        transactionRepository.save(transaction);
    }
}