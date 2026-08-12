package com.braindata.bms.service;

import java.util.List;

import com.braindata.bms.model.Account;

public interface RbiService {

	public String saveAccount(Account ac);
	public List<Account> getAllAccount(String name, int accNo);
	public String depositMony(int accNo,double balance);
	public String widrawalMoney(int accNo,double balance);
	public String checkBalance(int accNo);
	public Account getAccount(int accNo);
	public List<Account> getAccountbyName(String name);
	public List<Account> greAccountbyGender(String gender);
	public List<Account> getPages(int pageNo,int size,String sortBy);
	
}
