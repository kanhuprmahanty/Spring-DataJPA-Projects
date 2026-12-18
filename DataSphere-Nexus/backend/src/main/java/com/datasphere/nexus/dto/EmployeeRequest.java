package com.datasphere.nexus.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record EmployeeRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 140) String email,
        @NotBlank @Size(max = 40) String role,
        @NotNull @DecimalMin("0.00") BigDecimal salary,
        @NotNull Long departmentId
) {}
