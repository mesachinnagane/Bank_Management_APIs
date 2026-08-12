package com.braindata.bms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.braindata.bms.model.Account;
import com.braindata.bms.repository.SbiRepository;

@Service
public class SbiService implements RbiService {

	@Autowired
	private SbiRepository sr;

	@Override
	public String saveAccount(Account ac) {

		sr.save(ac);
		return null;
	}

	@Override
	public List<Account> getAllAccount(String name, int accNo) {

		if (name.equals("admin") && accNo == 10000) {
			List<Account> la = sr.findAll();
			return la;
		}

		return null;

	}

	@Override

	public String depositMony(int accNo, double balance) {

		Optional op = sr.findById(accNo);
		if (op.isPresent()) {
			Account ac = (Account) op.get();
			if (balance > 0) {
				double upBalance = balance + ac.getBalance();
				ac.setBalance(upBalance);
				sr.save(ac);
			} else {
				return "invalid Amount";
			}
		}

		return "Success";
	}

	@Override
	public String widrawalMoney(int accNo, double balance) {

		double reBalance = 0;
		Optional op = sr.findById(accNo);
		if (op.isPresent()) {
			Account ac = (Account) op.get();
			if (ac.getBalance() > balance) {
				reBalance = ac.getBalance() - balance;
				ac.setBalance(reBalance);
				sr.save(ac);

			} else {
				return "Insufficient Balance";
			}
		}

		return "Widrawal Success Your remaining balance is" + reBalance;
	}

	@Override
	public String checkBalance(int accNo) {
		Optional op = sr.findById(accNo);
		if (op.isPresent()) {
			Account ac = (Account) op.get();
			double avaiBalance = ac.getBalance();
			return "The Available Balance is:" + avaiBalance;

		}
		return "Invalid Account Number";
	}

	@Override
	public Account getAccount(int accNo) {
		Optional op= sr.findById(accNo);
		if(op.isPresent())
		{
			Account ac=(Account)op.get();
			return ac;
		}
		return null;
	}

	@Override
	public List<Account> getAccountbyName(String name) {
		
		List<Account> ac= sr.findByName(name);
		
		return ac;
	}

	@Override
	public List<Account> greAccountbyGender(String gender) {
		List<Account> la = sr.findByGender(gender);
		return la;
	}
	
	@Override
	public List<Account> getPages(int pageNo, int size , String sortBy)
	{
		 PageRequest pager = PageRequest.of(pageNo, size, Sort.by(sortBy));
		 
		Page<Account> page= sr.findAll(pager);
		
		List<Account> la =page.getContent();
		
		return la;
	}

	

}
