package com.example.EMS.service;

import com.example.EMS.entity.Employee;
import com.example.EMS.exception.ResourceNotFoundException;
import com.example.EMS.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        return repo.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        repo.deleteById(id);
    }

    @Override
    public List<Employee> getByDepartment(String dept) {
        return repo.findByDepartmentJPQL(dept);
    }

    @Override
    public List<Employee> getBySalaryGreaterThan(Double minSalary) {
        return repo.findBySalaryGreaterThan(minSalary);
    }

    @Override
    public List<Employee> searchByName(String name) {
        return repo.searchByName(name);
    }

    @Override
    public List<String> getAllEmails() {
        return repo.fetchAllEmails();
    }

    @Override
    public Double getAverageSalary() {
        return repo.getAverageSalary();
    }
}