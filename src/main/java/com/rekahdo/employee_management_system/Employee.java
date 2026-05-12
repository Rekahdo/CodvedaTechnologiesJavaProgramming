package com.rekahdo.employee_management_system;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Objects;

public class Employee {

    private static ArrayList<Employee> employees = new ArrayList<>();
    private static Integer idGen = 0;

    private Integer id;
    private String name;
    private BigDecimal salary;

    public Employee(Integer id) {
        this.id = id;
    }

    public Employee(String name, double salary) {
        this.id = ++idGen;
        this.name = name;
        this.salary = BigDecimal.valueOf(salary);
        employees.add(this);
    }

    // Add new employee
    public static void insert(Employee employee){
        employees.add(employee);
    }

    public static void insert(String name, double salary){
        insert(new Employee(name, salary));
    }

    // Select employee
    public static ArrayList<Employee> findAll(){
        return employees;
    }

    public static Employee findById(Integer id){
        return employees.stream()
                .filter(emp -> Objects.equals(emp.id, id))
                .findFirst().orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    public static void printAll(){
        employees.forEach(System.out::println);
    }

    // Update employee record
    public static void updateName(Integer id, String name){
        Employee emp = findById(id);
        emp.name = name;
    }

    public static void updateSalary(Integer id, double salary){
        Employee emp = findById(id);
        emp.salary = BigDecimal.valueOf(salary);
    }

    // Delete employee
    public static void delete(Integer id){
        employees.stream()
                .filter(emp -> Objects.equals(emp.id, id)).findFirst()
                .ifPresent(employee -> employees.remove(employee));
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee("Richard", 200);
        Employee emp2 = new Employee("John", 300);
        Employee emp3 = new Employee("Mary", 400);

        Employee.delete(1);
        Employee.printAll();
    }
}
