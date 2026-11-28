package com.repository;
import com.exception.DuplicateEmployeeException;
import com.model.Employee;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
    public Employee findById(Integer id) {
        return storage.get(id);
    }

    @Override
    public void update(Employee employee) {
        storage.put(employee.getId(), employee);
    }

    @Override
    public boolean deleteById(Integer id) {
        return storage.remove(id) != null;
    }

    @Override
    public List<Employee> findAll() {
        return List.copyOf(storage.values());
    }
}
