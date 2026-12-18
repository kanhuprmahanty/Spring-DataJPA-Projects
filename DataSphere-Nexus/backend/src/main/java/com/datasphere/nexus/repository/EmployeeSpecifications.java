package com.datasphere.nexus.repository;

import com.datasphere.nexus.entity.Employee;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

public final class EmployeeSpecifications {
    private EmployeeSpecifications() {}

    public static Specification<Employee> nameOrEmail(String search) {
        return (root, query, cb) -> {
            if (search == null || search.isBlank()) return cb.conjunction();
            String pattern = "%" + search.toLowerCase() + "%";
            return cb.or(cb.like(cb.lower(root.get("name")), pattern),
                         cb.like(cb.lower(root.get("email")), pattern));
        };
    }

    public static Specification<Employee> department(Long departmentId) {
        return (root, query, cb) -> departmentId == null
                ? cb.conjunction() : cb.equal(root.get("department").get("id"), departmentId);
    }

    public static Specification<Employee> salaryAtLeast(BigDecimal minimum) {
        return (root, query, cb) -> minimum == null
                ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("salary"), minimum);
    }
}
