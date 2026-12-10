package com.service;
import com.entity.Employee;
import java.util.List;

public interface EmployeeService {

    //add employee
    public void addEmployee(Employee employee);

    //get all employees
    public List<Employee> getAllEmployees();

    //get employee by id
    public Employee getEmployeeById(int id);

    //get employees by department
    public List<Employee> getEmployeesByDepartment(String department);

    //update employee
    public void updateEmployee(Employee employee);

    //delete employee
    public bollean deleteEmployee(int id);


    //get employees by minimumsalary
    public List<Employee> getEmployeesByMinimumSalary(double minimumSalary);

    //calculate total payroll
    public double calculateTotalPayroll();

    //get highest paid employee
    public double highestSalary();

    //calculate average salary
    public double calculateAverageSalary();


}