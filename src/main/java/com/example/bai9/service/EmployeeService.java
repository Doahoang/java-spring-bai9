package com.example.bai9.service;

import com.example.bai9.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private static final List<Employee> employees = new ArrayList<>();

    static {
        employees.add(new Employee(1, "Nguyễn Văn A", "a@gmail.com", 500));
        employees.add(new Employee(2, "Trần Thị B", "b@gmail.com", 700));
        employees.add(new Employee(3, "Lê Văn C", "c@gmail.com", 900));
    }

    public List<Employee> findAll() {
        return employees;
    }

    public Employee findById(int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
