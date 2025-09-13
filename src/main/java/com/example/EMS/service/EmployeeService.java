package com.example.EMS.service;

import java.util.List;
import java.util.Optional;

import com.example.EMS.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Optional<Employee> getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    List<Employee> getByDepartment(String dept);

    List<Employee> getBySalaryGreaterThan(Double minSalary);

    List<Employee> searchByName(String name);

    List<String> getAllEmails();

    Double getAverageSalary();
}
