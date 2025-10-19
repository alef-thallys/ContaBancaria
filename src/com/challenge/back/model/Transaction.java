package com.challenge.back.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Transaction {
	public enum Type {DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT}
	
	private final UUID id;
	private final Type type;
	private final BigDecimal amount;
	private final Instant when;
	private final String fromAccount; // can be null
	private final String toAccount; // can be null
	
	public Transaction(Type type, BigDecimal amount, Instant when, String fromAccount, String toAccount) {
		this.id = UUID.randomUUID();
		this.type = Objects.requireNonNull(type);
		this.amount = Objects.requireNonNull(amount);
		this.when = Objects.requireNonNull(when);
		this.fromAccount = fromAccount;
		this.toAccount = toAccount;
	}
	
	public UUID getId() {
		return id;
	}
	
	public Type getType() {
		return type;
	}
	
	public BigDecimal getAmount() {
		return amount;
	}
	
	public Instant getWhen() {
		return when;
	}
	
	public String getFromAccount() {
		return fromAccount;
	}
	
	public String getToAccount() {
		return toAccount;
	}
	
	@Override
	public String toString() {
		return "Transaction{" +
				"id=" + id +
				", type=" + type +
				", amount=" + amount +
				", when=" + when +
				", fromAccount='" + fromAccount + '\'' +
				", toAccount='" + toAccount + '\'' +
				'}';
	}
}
