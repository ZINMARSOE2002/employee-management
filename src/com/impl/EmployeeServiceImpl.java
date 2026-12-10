package com.impl;
import java.security.InvalidParameterException;
import java.util.List;
import java.util.Optional;

import com.entity.Employee;
import com.exception.InvalidEmployeeException;
import com.repository.EmployeeRepository;
import com.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository<Employee, Integer> employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository<Employee, Integer> employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //add employee
    @Override 
    public void addEmployee(Employee employee) {
         validateEmployee(employee);
         employeeRepository.add(employee);
    }

    //get all employees
    @Override 
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    //get employee by id
    @Override
    public Employee getEmployeeById(int id){
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isPresent()){
            return employee.get();
        }
        throw new InvalidEmployeeException("Employee does not exit with id " + id);
    }

    //get employees by department
    @Override
    public List<Employee> getEmployeesByDepartment(String department){
        return null;
    }

    //update employee
    @Override
    public void updateEmployee(Employee employee){
        validateEmployee(employee);
        employeeRepository.update(employee);
    }

    @Override
    public Boolean deleteEmployee(int id) {
        boolean isDelete = employeeRepository.deleteById(id);
        return isDelete;
    }

    //delete employee
//    @Override
//    public boolean deleteEmployee(int id){
//       boolean isDelete = employeeRepository.deleteById(id);
//       return isDelete;
//
//    }

    //get employees by minimumsalary
    @Override
    public List<Employee> getEmployeesByMinimumSalary(double minimumSalary){
        return null;
    }

    //calculate total payroll
    @Override
    public double calculateTotalPayroll(){
        return 0.0;
    }

    //get highest paid employee
    @Override
    public double highestSalary(){
        return 0.0;
    }

    //calculate average salary
    @Override
    public double calculateAverageSalary(){
        return 0.0;
    }

    private void validateEmployee(Employee employee){
        if (employee == null){
            throw new InvalidParameterException("Employee data is required");
        }
        if (employee.getId() <= 0) {
            throw new InvalidEmployeeException("Employee id must be greater than zero");
        }
        requiredText(employee.getName(), "Employee name is required");
        requiredText(employee.getDepartment(), "Employee department is required");
        if (employee.getSalary() <= 0){
            throw new InvalidEmployeeException("Employee salary must be greater than zero");
        }
    }

    private  void requiredText(String value, String message){
        if (value == null ||  value.trim().isEmpty()){
            throw new InvalidEmployeeException(message);
        }
    }

}