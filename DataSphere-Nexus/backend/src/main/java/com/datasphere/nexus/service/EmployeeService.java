package com.datasphere.nexus.service;

import com.datasphere.nexus.dto.*;
import com.datasphere.nexus.entity.*;
import com.datasphere.nexus.repository.*;
import org.springframework.cache.annotation.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository employees;
    private final DepartmentRepository departments;

    public EmployeeService(EmployeeRepository employees, DepartmentRepository departments) {
        this.employees = employees;
        this.departments = departments;
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> search(String q, Long departmentId, BigDecimal minSalary,
                                         int page, int size, String sort, String direction) {
        String safeSort = switch (sort == null ? "name" : sort) {
            case "salary", "email", "role", "createdAt" -> sort;
            default -> "name";
        };
        Sort ordering = "desc".equalsIgnoreCase(direction)
                ? Sort.by(safeSort).descending() : Sort.by(safeSort).ascending();
        Pageable pageable = PageRequest.of(Math.max(0, page), Math.min(Math.max(1, size), 50), ordering);
        var spec = EmployeeSpecifications.nameOrEmail(q)
                .and(EmployeeSpecifications.department(departmentId))
                .and(EmployeeSpecifications.salaryAtLeast(minSalary));
        return employees.findAll(spec, pageable).map(EmployeeResponse::from);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "employee-details", key = "#id")
    public EmployeeResponse get(Long id) {
        return employees.findDetailedById(id).map(EmployeeResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
    }

    public EmployeeResponse create(EmployeeRequest request) {
        if (employees.existsByEmail(request.email())) throw new IllegalArgumentException("Email already exists");
        Department department = departments.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));
        Employee employee = new Employee(request.name().trim(), request.email().trim().toLowerCase(),
                request.role().trim(), request.salary(), department);
        return EmployeeResponse.from(employees.save(employee));
    }

    @CacheEvict(value = "employee-details", key = "#id")
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = employees.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
        if (!employee.getEmail().equalsIgnoreCase(request.email())
                && employees.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Department department = departments.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));
        employee.update(request.name().trim(), request.email().trim().toLowerCase(),
                request.role().trim(), request.salary(), department);
        return EmployeeResponse.from(employees.save(employee));
    }

    @CacheEvict(value = "employee-details", key = "#id")
    public void delete(Long id) {
        if (!employees.existsById(id)) throw new IllegalArgumentException("Employee not found: " + id);
        employees.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Department> departments() { return departments.findAll(Sort.by("name")); }

    @Transactional(readOnly = true)
    public DashboardStats stats() {
        List<Employee> all = employees.findAll(PageRequest.of(0, 500)).getContent();
        List<DashboardStats.DepartmentStat> departmentStats = departments.findAll(Sort.by("name")).stream()
                .map(d -> {
                    List<Employee> group = all.stream()
                            .filter(e -> e.getDepartment().getId().equals(d.getId())).toList();
                    BigDecimal average = group.isEmpty() ? BigDecimal.ZERO :
                            group.stream().map(Employee::getSalary).reduce(BigDecimal.ZERO, BigDecimal::add)
                                    .divide(BigDecimal.valueOf(group.size()), 2, java.math.RoundingMode.HALF_UP);
                    return new DashboardStats.DepartmentStat(d.getName(), group.size(), average);
                }).toList();
        BigDecimal average = all.isEmpty() ? BigDecimal.ZERO :
                all.stream().map(Employee::getSalary).reduce(BigDecimal.ZERO, BigDecimal::add)
                        .divide(BigDecimal.valueOf(all.size()), 2, java.math.RoundingMode.HALF_UP);
        return new DashboardStats(employees.count(), departments.count(), average, departmentStats);
    }
}
