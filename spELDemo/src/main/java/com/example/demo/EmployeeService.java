package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    // Normal property value
    @Value("${employee.name}")
    private String name;

    // SpEL calculation
    @Value("#{${employee.salary} + ${employee.bonus}}")
    private int totalSalary;

    // SpEL condition
    @Value("#{${employee.salary} > 50000 ? 'Senior Employee' : 'Junior Employee'}")
    private String employeeType;

    public String getEmployeeDetails() {
        return "Name: " + name +
               ", Total Salary: " + totalSalary +
               ", Type: " + employeeType;
    }
}
