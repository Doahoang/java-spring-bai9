package com.example.bai9.controller;

import com.example.bai9.model.Employee;
import com.example.bai9.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeApiController {

    private final EmployeeService service;

    public EmployeeApiController(EmployeeService service) {
        this.service = service;
    }

    // 1️⃣ GET ALL
    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.findAll();
    }

    // 2️⃣ GET BY ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return service.findById(id);
    }
}
