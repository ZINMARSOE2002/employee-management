package com.impl;
import java.util.List;
import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {

    //add employee
    @Override 
    public void addEmployee(Employee employee){
     
    }

    //get all employees
    @Override 
    public List<Employee> getAllEmployees(){
        return null;
    }

    //get employee by id
    @Override
    public Employee getEmployeeById(int id){
        return null;
    }

    //get employees by department
    @Override
    public List<Employee> getEmployeesByDepartment(String department){
        return null;
    }

    //update employee
    @Override
    public void updateEmployee(Employee employee){
        
    }

    //delete employee
    @Override
    public void deleteEmployee(int id){

    }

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

}