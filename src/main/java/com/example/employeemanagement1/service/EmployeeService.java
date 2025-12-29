package com.example.employeemanagement1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement1.entity.Employee;
import com.example.employeemanagement1.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // CREATE
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // READ
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // UPDATE
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(employee.getName());
            existing.setDepartment(employee.getDepartment());
            return repository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}
