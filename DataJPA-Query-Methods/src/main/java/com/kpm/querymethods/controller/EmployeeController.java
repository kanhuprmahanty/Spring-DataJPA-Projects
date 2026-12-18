package com.kpm.querymethods.controller;

import com.kpm.querymethods.entity.Employee;
import com.kpm.querymethods.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping
    public List<Employee> all() { return service.all(); }

    @PostMapping
    public Employee create(@RequestBody Employee employee) { return service.save(employee); }

    @GetMapping("/department/{department}")
    public List<Employee> byDepartment(@PathVariable String department) {
        return service.byDepartment(department);
    }

    @GetMapping("/search")
    public List<Employee> search(@RequestParam String name) { return service.searchName(name); }

    @GetMapping("/age-above/{age}")
    public List<Employee> ageAbove(@PathVariable int age) { return service.ageAbove(age); }

    @GetMapping("/high-earners")
    public List<Employee> highEarners(@RequestParam(defaultValue = "50000") BigDecimal minimum) {
        return service.highEarners(minimum);
    }

    @GetMapping("/top-paid")
    public List<Employee> topPaid() { return service.topPaid(); }

    @GetMapping("/active")
    public List<Employee> active(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size) {
        return service.activeInPage(page, size);
    }

    @PatchMapping("/deactivate/{department}")
    public String deactivate(@PathVariable String department) {
        int updated = service.deactivateDepartment(department);
        return updated + " employee(s) deactivated";
    }
}
