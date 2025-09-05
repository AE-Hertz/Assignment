package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }
    @PostMapping
    public ResponseEntity<Employee> create(@Validated @RequestBody Employee e) { return ResponseEntity.ok(service.add(e)); }
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @Validated @RequestBody Employee e) { return ResponseEntity.ok(service.update(id,e)); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping
    public List<Employee> list() { return service.all(); }
    @GetMapping("/{id}")
    public Employee one(@PathVariable Long id) { return service.one(id); }
}