package com.example.BankApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BankApp.Entity.BankModel;
import com.example.BankApp.Entity.Bankdto;
import com.example.BankApp.Entity.ResponseStatus;
import com.example.BankApp.Entity.TransactionModel;
import com.example.BankApp.Service.BankService;
import com.example.BankApp.Service.TransactionService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/bank")
public class BankController {
	
	@Autowired
	private  BankService bankService;

	
	
	@Autowired
	private TransactionService transactionService;

	@GetMapping("/transactions/{acNumber}")
	public ResponseEntity<List<TransactionModel>> getTransactions(
	        @PathVariable String acNumber) {

	    return ResponseEntity.ok(
	        transactionService.getTransactions(acNumber)
	    );
	}
	@PostMapping("/create")
	public ResponseEntity<ResponseStatus> createAccount(@RequestBody Bankdto dto) {		
		return bankService.createAccount(dto);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStatus> getAll(){
		return bankService.getAll();
	}
	
	@PutMapping("/editAccount/{acNumber}")
	public ResponseEntity<ResponseStatus> editAccount(@PathVariable String acNumber,@RequestBody Bankdto dto){
		return bankService.editAccount(acNumber,dto);
	}
	
	@PutMapping("/depositAmount/{acNumber}/{ammount}")
	public ResponseEntity<ResponseStatus> depositAmount(@PathVariable String acNumber,@PathVariable Double ammount){
		return bankService.depositAmount(acNumber,ammount);
	}
	
	@PutMapping("/withdrawAmount/{pin}")
	public ResponseEntity<ResponseStatus> withdrawAmmount(@PathVariable String pin,@RequestBody Bankdto dto){
		return bankService.withdrawAmount(pin,dto);
	}
	
	@PostMapping("/login")
	public ResponseEntity<ResponseStatus> login(@RequestBody Bankdto dto){
		return bankService.login(dto);
	}
	
	@PutMapping("/forgotPin/{acNumber}")
	public ResponseEntity<ResponseStatus> forgotPin(
	        @PathVariable String acNumber,
	        @RequestBody Bankdto dto) {

	    return bankService.forgotPin(acNumber, dto);
	}
	
	@GetMapping("/accountDetails/{acNumber}")
	public ResponseEntity<ResponseStatus> accountDetails(
	        @PathVariable String acNumber) {

	    return bankService.accountDetails(acNumber);
	}
	

}
