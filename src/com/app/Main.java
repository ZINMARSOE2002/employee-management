package com.app;

import com.entity.Employee;
import com.impl.EmployeeServiceImpl;
import com.repository.EmployeeRepository;
import com.repository.InMemoryEmployeeRepository;
import com.service.EmployeeService;
import com.view.ConsoleView;

import java.io.Console;
//view(controller),
// service,
// repository,
// database
public class Main {

    public static void main(String[] args) {
        EmployeeRepository<Employee, Integer> employeeRepository = new InMemoryEmployeeRepository();
        EmployeeService employeeService = new EmployeeServiceImpl(employeeRepository);
        //loadSampleData(employeeService);
        System.out.println("Welcome to the Employee Management System!");
        //employeeService.getAllEmployees().forEach(System.out::println);
        ConsoleView view = new ConsoleView(employeeService);
        view.start();
    }

    public static void loadSampleData(EmployeeService employeeService) {
        employeeService.addEmployee(new Employee(1, "John Doe", "Engineering", 60000));
        employeeService.addEmployee(new Employee(2, "Jane Smith", "Marketing", 55000));
        employeeService.addEmployee(new Employee(3, "Alice Johnson", "Engineering", 70000));
        employeeService.addEmployee(new Employee(4, "Bob Brown", "Sales", 50000));
    }
}