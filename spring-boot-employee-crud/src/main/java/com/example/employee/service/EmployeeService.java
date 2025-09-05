package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }
    public Employee add(Employee e) { return repo.save(e); }
    public Employee update(Long id, Employee e) {
        Employee ex = repo.findById(id).orElseThrow();
        ex.setName(e.getName());
        ex.setDepartment(e.getDepartment());
        ex.setSalary(e.getSalary());
        return repo.save(ex);
    }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Employee> all() { return repo.findAll(); }
    public Employee one(Long id) { return repo.findById(id).orElseThrow(); }
}