package com.rekahdo.employee_management_system;

public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(Integer id) {
        super(String.format("404 - NOT_FOUND: Employee with ID '%d' not found", id));
    }

}
