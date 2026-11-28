package com.app;
import com.model.Employee;
import com.service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        
        // Entry point of the application
        System.out.println("Welcome to the Employee Management System!");
    }

    public static void loadSampleData(EmployeeService employeeService) {
        employeeService.addEmployee(new Employee(1, "John Doe", "Engineering", 60000));
        employeeService.addEmployee(new Employee(2, "Jane Smith", "Marketing", 55000));
        employeeService.addEmployee(new Employee(3, "Alice Johnson", "Engineering", 70000));
        employeeService.addEmployee(new Employee(4, "Bob Brown", "Sales", 50000));
    }
}