package com.challenge.back.model;

import java.util.Objects;
import java.util.UUID;

public class IndividualCustomer implements Customer {
	private final UUID id;
	private final String name;
	private final String cpf;
	
	public IndividualCustomer(String name, String cpf) {
		this.id = UUID.randomUUID();
		this.name = Objects.requireNonNull(name);
		this.cpf = Objects.requireNonNull(cpf);
	}
	
	@Override
	public UUID getId() {
		return id;
	}
	
	@Override
	public String getName() {
		return name;
	}
	
	public String getCpf() {
		return cpf;
	}
	
	@Override
	public String toString() {
		return "IndividualCustomer{" +
				"id=" + id +
				", name='" + name + '\'' +
				", cpf='" + cpf + '\'' +
				'}';
	}
}
