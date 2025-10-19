package com.challenge.back.service;

import com.challenge.back.model.Account;
import com.challenge.back.model.Customer;
import com.challenge.back.repository.InMemoryRepository;
import com.challenge.back.repository.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AccountService<T extends Customer> {
	private final Repository<Account<T>, UUID> accountRepository;
	
	public AccountService() {
		this.accountRepository = new InMemoryRepository<>(Account::getId);
	}
	
	public AccountService(Repository<Account<T>, UUID> repository) {
		this.accountRepository = repository;
	}
	
	public Account<T> createAccount(String accountNumber, T owner) {
		Account<T> account = new Account<>(accountNumber, owner);
		accountRepository.save(account);
		return account;
	}
	
	public Optional<Account<T>> findById(UUID id) {
		return accountRepository.findById(id);
	}
	
	public List<Account<T>> listAll() {
		return accountRepository.findAll();
	}
	
	public void deposit(UUID accountId, BigDecimal amount) {
		Account<T> account = accountRepository.findById(accountId)
				.orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountId));
		account.deposit(amount);
		accountRepository.save(account);
	}
	
	public void withdraw(UUID accountId, BigDecimal amount) {
		Account<T> account = accountRepository.findById(accountId)
				.orElseThrow(() -> new IllegalArgumentException("Account not found: " + accountId));
		account.withdraw(amount);
		accountRepository.save(account);
	}
	
	public void transfer(UUID fromAccountId, UUID toAccountId, BigDecimal amount) {
		if (fromAccountId.equals(toAccountId)) throw new IllegalArgumentException("Account need to be different");
		
		Account<T> from = accountRepository.findById(fromAccountId)
				.orElseThrow(() -> new IllegalArgumentException("Origin account not found: " + fromAccountId));
		Account<T> to = accountRepository.findById(toAccountId)
				.orElseThrow(() -> new IllegalArgumentException("Destination account not found: " + toAccountId));
		
		from.transferTo(to, amount);
		accountRepository.save(from);
		accountRepository.save(to);
	}
}
