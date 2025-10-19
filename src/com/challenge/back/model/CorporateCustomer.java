package com.challenge.back.model;

import java.util.Objects;
import java.util.UUID;

public class CorporateCustomer implements Customer {
	private final UUID id;
	private final String name;
	private final String cnpj;
	
	public CorporateCustomer(String name, String cnpj) {
		this.id = UUID.randomUUID();
		this.name = Objects.requireNonNull(name);
		this.cnpj = Objects.requireNonNull(cnpj);
	}
	
	@Override
	public UUID getId() {
		return id;
	}
	
	@Override
	public String getName() {
		return name;
	}
	
	public String getCnpj() {
		return cnpj;
	}
	
	@Override
	public String toString() {
		return "CorporateCustomer{" +
				"id=" + id +
				", name='" + name + '\'' +
				", cnpj='" + cnpj + '\'' +
				'}';
	}
}
