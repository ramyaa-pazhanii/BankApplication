package com.example.BankApp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.BankApp.Entity.BankModel;
import com.example.BankApp.Entity.Bankdto;
import com.example.BankApp.Entity.ResponseStatus;
import com.example.BankApp.Repository.BankRepository;

@Service
public class BankService {
	
	@Autowired
	private BankRepository bankRepository;
	
	@Autowired
	private TransactionService transactionService;

	public ResponseEntity<ResponseStatus> createAccount(Bankdto dto) {
		
		ResponseStatus s=new ResponseStatus();
		BankModel b=new BankModel();
		if(dto!=null) {
			b.setAccountHolderName(dto.getAccount_holder_name());
			b.setAccountNumber(dto.getAccount_number());
			b.setBalance(dto.getBalance());
			b.setPin(dto.getPin());
			bankRepository.save(b);
			
			
			s.setFlag(1);
			s.setResponseMessage("Success");
			s.setStatusCode(HttpStatus.OK.value());
			s.setResponse(b);
		}else {
			
			s.setFlag(2);
			s.setResponseMessage("Please enter valid value");
			
		}
		return new ResponseEntity<>(s,HttpStatus.OK);
	}

	public ResponseEntity<ResponseStatus> getAll() {
		ResponseStatus s=new ResponseStatus();
		List<BankModel>bank=bankRepository.findAll();
		if(bank!=null) {
			
			s.setResponse(bank);
			s.setFlag(1);
			s.setResponseMessage("Success");
			s.setStatusCode(HttpStatus.OK.value());
			
		}
		return new ResponseEntity<>(s,HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStatus> editAccount(String acNumber, Bankdto dto) {
		ResponseStatus s=new ResponseStatus();
		
		Optional<BankModel>b=bankRepository.findById(dto.getId());
		
		if(b.isEmpty()) {
			s.setFlag(2);
			s.setResponseMessage("This account holder is not present");
			return new ResponseEntity<>(s,HttpStatus.OK);
		}else {
			BankModel bank=b.get();
			bank.setAccountNumber(acNumber);
			bankRepository.save(bank);
			s.setResponse(bank);
			s.setFlag(1);
			s.setResponseMessage("Success");
			return new ResponseEntity<>(s,HttpStatus.OK);
			
		}
		
		
	}

	public ResponseEntity<ResponseStatus> depositAmount(String acNumber, Double ammount) {
		ResponseStatus s=new ResponseStatus();
		
		Optional<BankModel>b=bankRepository.findByAccountNumber(acNumber);
		if(b.isEmpty() || ammount <0) {
			s.setFlag(2);
			s.setResponseMessage("Please enter valid account number");
		}else {
			
			BankModel bank=b.get();
			bank.setBalance(bank.getBalance()+ammount);
			bankRepository.save(bank);
			s.setResponse(bank);
			
			transactionService.saveTransaction(
				    bank.getAccountNumber(),
				    "DEPOSIT",
				    ammount
				);
			
			s.setFlag(1);
			s.setResponseMessage("Success");
			return new ResponseEntity<>(s,HttpStatus.OK);
			
		}
		return new ResponseEntity<>(s,HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStatus> withdrawAmount(String pin, Bankdto dto) {
		ResponseStatus s=new ResponseStatus();
		
		Optional<BankModel>bank=bankRepository.findByAccountNumberAndPin(dto.getAccount_number(),pin);
		
		if(bank.isEmpty()) {
			
			s.setFlag(2);
			s.setResponseMessage("Enter account number or pin is invalid!");
		}else {
			
			BankModel b=bank.get();
			if(b.getBalance()>=dto.getBalance()) {
				
				b.setBalance(b.getBalance()-dto.getBalance());
				bankRepository.save(b);
				
				s.setResponse(b);
				transactionService.saveTransaction(
					    b.getAccountNumber(),
					    "WITHDRAW",
					    dto.getBalance()
					);
				s.setFlag(1);
				s.setResponseMessage("Success");
				s.setStatusCode(HttpStatus.OK.value());
			}else {
				s.setFlag(2);
				s.setResponseMessage("Enter amount is greaterthan balance ammount");
				
			}
			
			
		}
		
		return new ResponseEntity<>(s,HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStatus> login(Bankdto dto) {
		
		
        ResponseStatus s=new ResponseStatus();
		
		Optional<BankModel>bank=bankRepository.findByAccountNumberAndPin(dto.getAccount_number(),dto.getPin());
		
			
			if (bank.isEmpty()) {
			    s.setFlag(2);
			    s.setResponseMessage("Invalid Account Number or PIN");
			    s.setStatusCode(HttpStatus.UNAUTHORIZED.value());

			    return new ResponseEntity<>(s, HttpStatus.UNAUTHORIZED);
			
		}else {
			BankModel b=bank.get();
			s.setResponse(b);
			s.setFlag(1);
			s.setResponseMessage("Success");
			s.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<>(s,HttpStatus.OK);
		}
			
		
	}
	
	public ResponseEntity<ResponseStatus> forgotPin(String acNumber, Bankdto dto) {

	    ResponseStatus s = new ResponseStatus();

	    Optional<BankModel> b =
	        bankRepository.findByAccountNumber(acNumber);

	    if (b.isEmpty()) {
	        s.setFlag(2);
	        s.setResponseMessage("Account number not found!");
	    } else {
	        BankModel bank = b.get();

	        bank.setPin(dto.getPin());
	        bankRepository.save(bank);

	        s.setFlag(1);
	        s.setResponse(bank);
	        s.setResponseMessage("PIN updated successfully!");
	        s.setStatusCode(HttpStatus.OK.value());
	    }

	    return new ResponseEntity<>(s, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStatus> accountDetails(String acNumber) {

	    ResponseStatus s = new ResponseStatus();

	    Optional<BankModel> b =
	        bankRepository.findByAccountNumber(acNumber);

	    if (b.isEmpty()) {
	        s.setFlag(2);
	        s.setResponseMessage("Account not found!");
	    } else {
	        s.setFlag(1);
	        s.setResponse(b.get());
	        s.setResponseMessage("Account details fetched successfully");
	        s.setStatusCode(HttpStatus.OK.value());
	    }

	    return new ResponseEntity<>(s, HttpStatus.OK);
	}

}
