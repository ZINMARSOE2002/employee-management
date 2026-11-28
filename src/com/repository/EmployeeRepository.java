package com.repository;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository<T, ID> {

    void add(T item);

    Optional<T> findById(ID id);

    void update(T item);

    boolean deleteById(ID id);

    List<T> findAll();

}
