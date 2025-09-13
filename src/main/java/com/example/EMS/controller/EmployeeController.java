package com.example.EMS.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EMS.entity.Employee;
import com.example.EMS.exception.ResourceNotFoundException;
import com.example.EMS.service.EmployeeService;


@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // POST /employees
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        Employee created = service.createEmployee(employee);
        return ResponseEntity.ok(created);
    }

    // GET /employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    // GET /employees/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    // PUT /employees/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        Employee updated = service.updateEmployee(id, employee);
        return ResponseEntity.ok(updated);
    }

    // DELETE /employees/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    // GET /employees/department/{dept}
    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Employee>> byDept(@PathVariable String dept) {
        return ResponseEntity.ok(service.getByDepartment(dept));
    }

    // GET /employees/salary/{min}
    @GetMapping("/salary/{min}")
    public ResponseEntity<List<Employee>> bySalary(@PathVariable Double min) {
        return ResponseEntity.ok(service.getBySalaryGreaterThan(min));
    }

    // GET /employees/search/{name}
    @GetMapping("/search/{name}")
    public ResponseEntity<List<Employee>> searchByName(@PathVariable String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }

    // GET /employees/emails
    @GetMapping("/emails")
    public ResponseEntity<List<String>> emails() {
        return ResponseEntity.ok(service.getAllEmails());
    }

    // GET /employees/average-salary
    @GetMapping("/average-salary")
    public ResponseEntity<Double> averageSalary() {
        return ResponseEntity.ok(service.getAverageSalary());
    }
}