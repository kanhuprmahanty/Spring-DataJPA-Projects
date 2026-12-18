package com.kpm.querymethods.service;

import com.kpm.querymethods.entity.Employee;
import com.kpm.querymethods.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> all() { return repository.findAll(); }
    public List<Employee> byDepartment(String department) { return repository.findByDepartment(department); }
    public List<Employee> searchName(String keyword) { return repository.findByNameContainingIgnoreCase(keyword); }
    public List<Employee> ageAbove(int age) { return repository.findByAgeGreaterThan(age); }
    public List<Employee> highEarners(BigDecimal minimum) { return repository.findHighEarners(minimum); }
    public List<Employee> topPaid() { return repository.findTop3ByOrderBySalaryDesc(); }
    public List<Employee> activeInPage(int page, int size) {
        Page<Employee> result = repository.findByActiveTrue(
            PageRequest.of(page, size, Sort.by("name").ascending()));
        return result.getContent();
    }

    @Transactional
    public int deactivateDepartment(String department) {
        return repository.deactivateDepartment(department);
    }

    public Employee save(Employee employee) { return repository.save(employee); }
}
