package com.challenge.back.model;

import com.challenge.back.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

public class Account<T extends Customer> {
	private final UUID id;
	private final String accountNumber;
	private final T owner;
	private BigDecimal balance;
	private final List<Transaction> transactions = new ArrayList<>();
	
	// Use lock garante operations to be thread-safe per instance
	private final ReentrantLock lock = new ReentrantLock();
	
	public Account(String accountNumber, T owner) {
		this.id = UUID.randomUUID();
		this.accountNumber = Objects.requireNonNull(accountNumber);
		this.owner = Objects.requireNonNull(owner);
		this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
	}
	
	public UUID getId() {
		return id;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public T getOwner() {
		return owner;
	}
	
	public BigDecimal getBalance() {
		lock.lock();
		try {
			return balance;
		} finally {
			lock.unlock();
		}
	}
	
	public List<Transaction> getTransactions() {
		lock.lock();
		try {
			return transactions;
		} finally {
			lock.unlock();
		}
	}
	
	public void deposit(BigDecimal amount) {
		Objects.requireNonNull(amount, "amount required");
		if (amount.signum() <= 0) throw new IllegalArgumentException("deposit amount must be positive");
		lock.lock();
		try {
			balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
			transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, Instant.now(), this.accountNumber, null));
		} finally {
			lock.unlock();
		}
	}
	
	public void withdraw(BigDecimal amount) {
		Objects.requireNonNull(amount, "amount required");
		if (amount.signum() <= 0) throw new IllegalArgumentException("withdraw amount must be positive");
		lock.lock();
		try {
			if (balance.compareTo(amount) < 0) {
				throw new InsufficientFundsException("insufficient balance");
			}
			balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
			transactions.add(new Transaction(Transaction.Type.WITHDRAW, amount, Instant.now(), this.accountNumber, null));
		} finally {
			lock.unlock();
		}
	}
	
	public void transferTo(Account<T> target, BigDecimal amount) {
		Objects.requireNonNull(target, "target required");
		Objects.requireNonNull(amount, "amount required");
		if (amount.signum() <= 0) throw new IllegalArgumentException("transfer amount must be positive");
		
		Account<T> first = this.getId().compareTo(target.id) < 0 ? this : target;
		Account<T> second = first == this ? target : this;
		
		first.lock.lock();
		second.lock.lock();
		
		try {
			if (this.balance.compareTo(amount) < 0) {
				throw new InsufficientFundsException("insufficient balance to transfer");
			}
			this.balance = this.balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
			target.balance = target.balance.add(amount).setScale(2, RoundingMode.HALF_UP);
			
			Transaction out = new Transaction(Transaction.Type.TRANSFER_OUT, amount, Instant.now(), this.accountNumber, target.accountNumber);
			Transaction in = new Transaction(Transaction.Type.TRANSFER_IN, amount, Instant.now(), this.accountNumber, target.accountNumber);
			
			this.transactions.add(out);
			target.transactions.add(in);
		} finally {
			second.lock.unlock();
			first.lock.unlock();
		}
	}
	
	@Override
	public String toString() {
		return "Account{" +
				"id=" + id +
				", accountNumber='" + accountNumber + '\'' +
				", owner=" + owner +
				", balance=" + balance +
				", transactions=" + transactions +
				", lock=" + lock +
				'}';
	}
}
