package com.kpm.jpqlnative.service;

import com.kpm.jpqlnative.dto.EmployeeSummary;
import com.kpm.jpqlnative.entity.Employee;
import com.kpm.jpqlnative.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> all() { return repository.findAll(); }
    public List<Employee> aboveSalary(BigDecimal minimum) { return repository.findEmployeesAboveSalary(minimum); }
    public List<Employee> searchName(String keyword) { return repository.searchByName(keyword); }
    public List<Employee> byDepartment(String name) { return repository.findByDepartmentName(name); }
    public Optional<Employee> withDepartment(Long id) { return repository.findWithDepartment(id); }
    public List<EmployeeSummary> summaries(String department) { return repository.findSummaries(department); }
    public List<Employee> nativeAboveSalary(BigDecimal minimum) { return repository.findByMinimumSalaryNative(minimum); }
    public Page<Employee> pageBySalary(BigDecimal minimum, int page, int size) {
        return repository.findByMinimumSalary(minimum,
            PageRequest.of(page, size, Sort.by("salary").descending()));
    }
    public Page<Employee> nativeDepartmentPage(String department, int page, int size) {
        return repository.findByDepartmentNative(department,
            PageRequest.of(page, size, Sort.by("name").ascending()));
    }
    public long countInDepartment(String name) { return repository.countInDepartment(name); }
    public BigDecimal averageSalary() { return repository.findAverageSalary(); }
    public long countAgeAtLeast(int age) { return repository.countAgeAtLeastNative(age); }

    @Transactional
    public int increaseSalaries(String department, BigDecimal increment) {
        return repository.increaseDepartmentSalaries(department, increment);
    }
}
