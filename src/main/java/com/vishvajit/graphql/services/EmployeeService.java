package com.vishvajit.graphql.services;

import java.util.List;

import com.vishvajit.graphql.dto.EmployeeDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishvajit.graphql.entity.Employee;
import com.vishvajit.graphql.repository.EmployeeRepo;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public Employee getEmployee(int id) {
        return employeeRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Employee with given id does not exits")
        );
    }

    public String addEmployee(EmployeeDto employee) {
        employeeRepo.save(new Employee(employee.getName(), employee.getAge(), employee.getAddress()));

        return "Saved employee successfully";
    }

    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }
}
