package com.repository;
import com.exception.DuplicateEmployeeException;
import com.entity.Employee;

import java.util.*;

public class InMemoryEmployeeRepository implements EmployeeRepository<Employee, Integer> {
    
    private final Map<Integer, Employee> storage = new LinkedHashMap<>();

    @Override
    public void add(Employee employee) {
        if (storage.containsKey(employee.getId())) {
            throw new DuplicateEmployeeException("An employee with id " + employee.getId() + " already exists.");
        }
        storage.put(employee.getId(), employee);
}

    @Override
    public Optional<Employee> findById(Integer id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void update(Employee employee) {
        storage.put(employee.getId(), employee);
    }

    @Override
    public boolean deleteById(Integer id) {
        //return storage.remove(id) != null;
        boolean isDelete = false;
       isDelete = storage.remove(id) != null ? true : false;
       return isDelete;
    }

    @Override
    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        for (Employee employee : storage.values()) {
            employees.add(employee);
        }
        return employees;
    }
}
