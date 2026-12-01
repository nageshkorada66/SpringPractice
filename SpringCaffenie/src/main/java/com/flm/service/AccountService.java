package com.flm.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.flm.dao.AccountRepository;
import com.flm.model.Account;

@Service

public class AccountService {
	
	@Autowired
	AccountRepository accountRepository;

	public Account createAccount(Account account) {
		
		return accountRepository.save(account);
	}

	@Cacheable(value = "accounts", key = "#id")
	public Account getAccountById(long id) {
		// TODO Auto-generated method stub
		return accountRepository.findById(id).get();
	}

	@CachePut(value = "accounts", key = "#id")
	public Account updateAccount(long id, Account account) {
		// TODO Auto-generated method stub
		Account account2 = accountRepository.findById(id).get();
		
		BeanUtils.copyProperties(account, account2);
		account2.setAccountId(id);
		
		return accountRepository.save(account2);
	}

	@CacheEvict(value = "accounts", key = "#id")
	public String deleteAccount(long id) {
		// TODO Auto-generated method stub
		accountRepository.deleteById(id);
		return "Account Deleted";
	}
	
}
