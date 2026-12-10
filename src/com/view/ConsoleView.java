package com.view;

import com.entity.Employee;
import com.exception.DuplicateEmployeeException;
import com.exception.InvalidEmployeeException;
import com.service.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final EmployeeService employeeService;
    private final Scanner scanner;

    public ConsoleView(EmployeeService employeeService) {
        this.employeeService = employeeService;
        this.scanner = new Scanner(System.in);
    }

    public void start(){
        boolean running = true;
        while(running){
            printMenu();
            int choice = readInt("Choose an operation:::::::::: ");
            switch(choice){
                case 1:
                    addEmployee();
                    break;
                case 2:
                    updateEmployee();
                    break;
                case 3:
                    deleteEmployee();
                    break;
                case 4:
                    showAllEmployees();
                    break;
                case 5:
                    getEmployeeById();
                    break;
                case 6:
                    employeeService.getEmployeesByDepartment(null);
                    break;
                case 7:
                    employeeService.getEmployeesByMinimumSalary(0);
                    break;
                case 8:
                    employeeService.calculateTotalPayroll();
                case 9:
                    employeeService.calculateAverageSalary();
                    break;
                case 0:
                    running = false;
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Enter a number from the menu");
                    break;
            }
            System.out.println();
        }
    }

    private void printMenu(){
        System.out.println("1. Add Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Remove Employee");
        System.out.println("4. View All Employees");
        System.out.println("5. View Employee by Id");
        System.out.println("6. View Employees by Department");
        System.out.println("7. View Employees by minimum Salary");
        System.out.println("8. Payroll Summary");
        System.out.println("9. Average Salary");
        System.out.println("0. Exit");
    }
    private int readInt(String prompt){
        while(true){
            System.out.print(prompt);
            String input = scanner.nextLine();
            try{
                return Integer.parseInt(input);
            }catch(NumberFormatException e){
                System.out.println("Please enter an number");
            }
        }
    }

    private void showAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("All Employees:");
        for (Employee employee : employees) {
            System.out.println("ID: " + employee.getId()
                    + ", Name: " + employee.getName()
                    + ", Department: " + employee.getDepartment()
                    + ", Salary: " + employee.getSalary());
        }
    }

    private void addEmployee() {
        try {
            employeeService.addEmployee(readEmployee());
            System.out.println("Employee added successfully.");
        } catch (InvalidEmployeeException | DuplicateEmployeeException e) {
            System.out.println(e.getMessage());
        }
    }

    private Employee readEmployee(){
        int id = readInt("Employee ID: ");
        String name = readRequiredText("Employee Name: ");
        String departmentName = readRequiredText("Department Name: ");
        double salary = readDouble("Employee Salary: ");
        return new Employee(id, name, departmentName, salary);
    }

    private void getEmployeeById(){
        try {
            int id = readInt("Employee ID: ");
            Employee employee = employeeService.getEmployeeById(id);
            System.out.println("Id:" + employee.getId()+ " Name:" +employee.getName() +" Department:"
                    +employee.getDepartment() +" Salary:"+ employee.getSalary());
        }catch(InvalidEmployeeException e){
            System.out.println(e.getMessage());
        }

    }

    private void updateEmployee(){
        try {
            int id = readInt("Employee ID: ");
            Employee employee = employeeService.getEmployeeById(id);
            if (employee == null) {
                throw new InvalidEmployeeException("Employee with id " + id + " does not exist.");
            }
            String name = readRequiredText("Employee Name: ");
            String departmentName = readRequiredText("Department Name: ");
            double salary = readDouble("Employee Salary: ");
            employee.setName(name);
            employee.setDepartment(departmentName);
            employee.setSalary(salary);
            employeeService.updateEmployee(employee);
            System.out.println("Employee updated successfully.");
        }catch(InvalidEmployeeException e){
            System.out.println(e.getMessage());
        }
    }
    private void deleteEmployee(){
        
        try{
            int id = readInt("Enter Employee ID: ");
            Employee employee = employeeService.getEmployeeById(id);
            boolean isDelete = employeeService.deleteEmployee(id);
            if(isDelete){
                System.out.println("Successfully deleted");
            }else{
                System.out.println(" Error occoured");
            }
        }catch(InvalidEmployeeException e){
            System.out.println(e.getMessage());
        }
    }

    private String readRequiredText(String prompt){
        while(true){
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if(!value.isEmpty()){
                return value;
            }
            System.out.println("This field is required.");
        }
    }

    private double readDouble(String prompt){
        while(true){
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try{
                return Double.parseDouble(value);
            } catch(NumberFormatException e){
                System.out.println("Please enter a number");
            }
        }
    }
}
