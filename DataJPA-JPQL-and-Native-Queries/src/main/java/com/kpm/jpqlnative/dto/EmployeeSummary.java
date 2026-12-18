package com.kpm.jpqlnative.dto;

import java.math.BigDecimal;

// Constructor projection target used by the JPQL SELECT NEW expression.
public record EmployeeSummary(Long id, String name, String email,
                              BigDecimal salary, String departmentName) {}
