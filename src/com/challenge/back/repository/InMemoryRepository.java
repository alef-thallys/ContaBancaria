package com.challenge.back.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T, ID> implements Repository<T, ID> {
	private final Map<ID, T> store = new ConcurrentHashMap<>();
	private final IdExtractor<T, ID> idExtractor;
	
	public interface IdExtractor<T, ID> {
		ID getId(T entity);
	}
	
	public InMemoryRepository(IdExtractor<T, ID> idExtractor) {
		this.idExtractor = idExtractor;
	}
	
	@Override
	public T save(T entity) {
		ID id = idExtractor.getId(entity);
		store.put(id, entity);
		return entity;
	}
	
	@Override
	public Optional<T> findById(ID id) {
		return Optional.ofNullable(store.get(id));
	}
	
	@Override
	public List<T> findAll() {
		return new ArrayList<>(store.values());
	}
	
	@Override
	public void deleteById(ID id) {
		store.remove(id);
	}
}
