package com.kpm.performanceoptimization.config;

import com.kpm.performanceoptimization.entity.Department;
import com.kpm.performanceoptimization.entity.Employee;
import com.kpm.performanceoptimization.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner seed(EmployeeRepository employees, DepartmentRepository departments) {
        return args -> {
            if (employees.count() == 0) {
                Department it = departments.save(new Department("IT"));
                Department hr = departments.save(new Department("HR"));
                Department finance = departments.save(new Department("Finance"));
                employees.save(new Employee("Aarav Sharma", "aarav@example.com", it, new BigDecimal("65000")));
                employees.save(new Employee("Priya Das", "priya@example.com", hr, new BigDecimal("48000")));
                employees.save(new Employee("Rohan Patil", "rohan@example.com", it, new BigDecimal("82000")));
                employees.save(new Employee("Sneha Rao", "sneha@example.com", finance, new BigDecimal("56000")));
            }
        };
    }
}
