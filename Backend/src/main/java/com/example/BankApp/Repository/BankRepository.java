package com.example.BankApp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BankApp.Entity.BankModel;

@Repository
public interface BankRepository extends JpaRepository<BankModel,Long> {

	Optional<BankModel> findByAccountNumber(String acNumber);

	Optional<BankModel> findByAccountNumberAndPin(String account_number, String pin);

	

}
