package com.vishvajit.graphql.controller;

import com.vishvajit.graphql.dto.EmployeeDto;
import com.vishvajit.graphql.entity.Employee;
import com.vishvajit.graphql.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @QueryMapping
    public Employee getEmployee(@Argument int id) {
        return employeeService.getEmployee(id);
    }

    @MutationMapping
    public String addEmployee(@Argument EmployeeDto employee) {
        return employeeService.addEmployee(employee);
    }

    @QueryMapping
    public List<Employee> getAllEmployee() {
        return employeeService.getAllEmployee();
    }
}
