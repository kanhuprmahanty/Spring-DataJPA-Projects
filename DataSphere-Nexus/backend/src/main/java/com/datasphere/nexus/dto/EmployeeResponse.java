package com.datasphere.nexus.dto;

import com.datasphere.nexus.entity.Employee;
import java.math.BigDecimal;
import java.time.Instant;

public record EmployeeResponse(
        Long id, String name, String email, String role, BigDecimal salary,
        Long departmentId, String department, Long version,
        Instant createdAt, Instant updatedAt, String createdBy, String updatedBy
) {
    public static EmployeeResponse from(Employee e) {
        return new EmployeeResponse(e.getId(), e.getName(), e.getEmail(), e.getRole(),
                e.getSalary(), e.getDepartment().getId(), e.getDepartment().getName(),
                e.getVersion(), e.getCreatedAt(), e.getUpdatedAt(), e.getCreatedBy(), e.getUpdatedBy());
    }
}
