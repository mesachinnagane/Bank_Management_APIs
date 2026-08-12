package com.braindata.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.braindata.bms.model.Account;
import com.braindata.bms.service.RbiService;

@RestController
public class BankController {

	@Autowired
	private RbiService rs;

	@PostMapping("/account")
	public void addAccount(@RequestBody Account account) {
		rs.saveAccount(account);
	}

	@GetMapping("/showAll/{name}/{accNo}")
	public List<Account> getAllAccount(@PathVariable String name, @PathVariable int accNo) {
		List<Account> la = rs.getAllAccount(name, accNo);
		return la;
	}

	@PutMapping("/deposite/{accNo}/{balance}")
	public String depositBalance(@PathVariable int accNo, @PathVariable double balance) {
		String code = rs.depositMony(accNo, balance);
		return code;
	}

	@PutMapping("/widraw/{accNo}/{balance}")
	public String widrawalbalance(@PathVariable int accNo, @PathVariable double balance) {
		String Successcode = rs.widrawalMoney(accNo, balance);
		return Successcode;
	}

	@GetMapping("checkBalance/{accNo}")
	public String checkBalance(@PathVariable int accNo) {
		String result = rs.checkBalance(accNo);
		return result;
	}
	

	@GetMapping("/getAccount/{accNo}")
	public Account accDetails(@PathVariable int accNo) {
		Account ac=rs.getAccount(accNo);
		return ac;
	}
	

	@GetMapping("/getByName/{name}")
	public List<Account> accDetailsByname(@PathVariable String name) {
		List<Account> ac=rs.getAccountbyName(name);
		return ac;
	}
	
	@GetMapping("/getByGender/{gender}")
	public List<Account> byGender(@PathVariable String gender)
	{
		List<Account> la = rs.greAccountbyGender(gender);
		return la;
	}
	@GetMapping("/pageAndSort/{pageNo}/{size}/{sortBy}")
	public List<Account> pageSorting(@PathVariable int pageNo,@PathVariable int size ,@PathVariable String sortBy)
	{
		List<Account> la = rs.getPages(pageNo,size,sortBy);
		
		return la;
	}
	
	
}
