package com.datasphere.nexus.dto;

import java.math.BigDecimal;
import java.util.List;

public record DashboardStats(long totalEmployees, long totalDepartments,
                             BigDecimal averageSalary, List<DepartmentStat> departments) {
    public record DepartmentStat(String department, long employees, BigDecimal averageSalary) {}
}
