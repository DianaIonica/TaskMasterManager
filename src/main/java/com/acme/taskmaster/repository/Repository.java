package com.acme.taskmaster.repository;


import java.util.*;


public interface Repository<T, ID> {
Optional<T> findById(ID id);
List<T> findAll();
T save(T entity);
}