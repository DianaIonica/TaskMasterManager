package com.acme.taskmaster.repository.support;


import com.acme.taskmaster.repository.Repository;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


public class RepositoryCacheDecorator<T, ID> implements Repository<T, ID> {
private final Repository<T, ID> delegate;
private final Map<ID, T> cache = new ConcurrentHashMap<>();


public RepositoryCacheDecorator(Repository<T, ID> delegate) { this.delegate = delegate; }


@Override public Optional<T> findById(ID id) {
return Optional.ofNullable(cache.computeIfAbsent(id, k -> delegate.findById(id).orElse(null)));
}
@Override public List<T> findAll() { return delegate.findAll(); }
@Override public T save(T entity) { cache.clear(); return delegate.save(entity); }
}