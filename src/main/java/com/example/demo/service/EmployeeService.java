package com.example.demo.service;

import com.example.demo.execption.EmployeeNotFoundException;
import com.example.demo.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class EmployeeService {
    List<Employee> emp = new ArrayList<>();

    public Employee addEmployee(Employee employee) {
        if (employee.getName() == null) {
            throw new EmployeeNotFoundException("Employee name cannot be null");
        }
        return employee;

    }
}
