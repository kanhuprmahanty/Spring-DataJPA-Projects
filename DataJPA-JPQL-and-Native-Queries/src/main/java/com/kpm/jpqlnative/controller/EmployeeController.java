package com.kpm.jpqlnative.controller;

import com.kpm.jpqlnative.dto.EmployeeSummary;
import com.kpm.jpqlnative.entity.Employee;
import com.kpm.jpqlnative.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping("/employees")
    public List<Employee> all() { return service.all(); }

    @GetMapping("/employees/jpql/high-salary")
    public List<Employee> highSalary(@RequestParam(defaultValue = "50000") BigDecimal minimum) {
        return service.aboveSalary(minimum);
    }

    @GetMapping("/employees/jpql/search")
    public List<Employee> search(@RequestParam String keyword) { return service.searchName(keyword); }

    @GetMapping("/employees/jpql/department/{name}")
    public List<Employee> byDepartment(@PathVariable String name) { return service.byDepartment(name); }

    @GetMapping("/employees/jpql/{id}/with-department")
    public Optional<Employee> withDepartment(@PathVariable Long id) { return service.withDepartment(id); }

    @GetMapping("/employees/jpql/summary/{department}")
    public List<EmployeeSummary> summaries(@PathVariable String department) {
        return service.summaries(department);
    }

    @GetMapping("/employees/jpql/page")
    public Page<Employee> jpqlPage(@RequestParam(defaultValue = "50000") BigDecimal minimum,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "5") int size) {
        return service.pageBySalary(minimum, page, size);
    }

    @GetMapping("/employees/native/high-salary")
    public List<Employee> nativeHighSalary(@RequestParam(defaultValue = "50000") BigDecimal minimum) {
        return service.nativeAboveSalary(minimum);
    }

    @GetMapping("/employees/native/department/{name}")
    public Page<Employee> nativeDepartment(@PathVariable String name,
                                           @RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "5") int size) {
        return service.nativeDepartmentPage(name, page, size);
    }

    @GetMapping("/reports/department-count/{name}")
    public long departmentCount(@PathVariable String name) { return service.countInDepartment(name); }

    @GetMapping("/reports/average-salary")
    public BigDecimal averageSalary() { return service.averageSalary(); }

    @GetMapping("/reports/native/age-count")
    public long ageCount(@RequestParam(defaultValue = "25") int minimumAge) {
        return service.countAgeAtLeast(minimumAge);
    }

    @PatchMapping("/departments/{name}/salary-increase")
    public String increaseSalary(@PathVariable String name,
                                 @RequestParam(defaultValue = "1000") BigDecimal amount) {
        int updated = service.increaseSalaries(name, amount);
        return updated + " employee salary record(s) updated";
    }
}
