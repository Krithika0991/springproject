package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.LoggerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
        private final LoggerService loggerService;

    public EmployeeController(EmployeeService employeeService, LoggerService loggerService) {
        this.employeeService = employeeService;
        this.loggerService = loggerService;
    }

    @PostMapping
    public ResponseEntity<List<Employee>> addEmployees(@RequestBody List<Employee> employees) {
        loggerService.log("Success");
            if (!employees.isEmpty()) {
                employees.forEach(employeeService::addEmployee);
            }

        return new ResponseEntity<>(employees, HttpStatus.CREATED);
    }
}
