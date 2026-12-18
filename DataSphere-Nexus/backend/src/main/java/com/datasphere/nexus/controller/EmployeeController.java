package com.datasphere.nexus.controller;

import com.datasphere.nexus.dto.*;
import com.datasphere.nexus.entity.Department;
import com.datasphere.nexus.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping("/employees")
    public Page<EmployeeResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) BigDecimal minSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size,
            @RequestParam(defaultValue = "name") String sort,
            @RequestParam(defaultValue = "asc") String direction) {
        return service.search(q, departmentId, minSalary, page, size, sort, direction);
    }

    @GetMapping("/employees/{id}")
    public EmployeeResponse get(@PathVariable Long id) { return service.get(id); }

    @PostMapping("/employees")
    public EmployeeResponse create(@Valid @RequestBody EmployeeRequest request) { return service.create(request); }

    @PutMapping("/employees/{id}")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/employees/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }

    @GetMapping("/departments")
    public List<Department> departments() { return service.departments(); }

    @GetMapping("/dashboard")
    public DashboardStats dashboard() { return service.stats(); }
}
