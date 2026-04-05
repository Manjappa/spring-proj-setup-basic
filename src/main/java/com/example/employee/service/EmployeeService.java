package com.example.employee.service;

import com.example.employee.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final Map<Long, Employee> employees = new ConcurrentHashMap<>();

    public EmployeeService() {
        employees.put(1L, new Employee(1L, "Alice Johnson", "Engineering", "alice@example.com"));
        employees.put(2L, new Employee(2L, "Bob Smith", "HR", "bob@example.com"));
        employees.put(3L, new Employee(3L, "Carol Lee", "Finance", "carol@example.com"));
    }

    public List<Employee> findAll() {
        return employees.values().stream().collect(Collectors.toList());
    }

    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }
}
