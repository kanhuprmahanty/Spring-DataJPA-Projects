package com.kpm.jpqlnative.config;

import com.kpm.jpqlnative.entity.Department;
import com.kpm.jpqlnative.entity.Employee;
import com.kpm.jpqlnative.repository.DepartmentRepository;
import com.kpm.jpqlnative.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadData(DepartmentRepository departments, EmployeeRepository employees) {
        return args -> {
            if (departments.count() == 0) {
                Department it = departments.save(new Department("IT"));
                Department hr = departments.save(new Department("HR"));
                Department finance = departments.save(new Department("Finance"));

                employees.save(new Employee("Aarav Sharma", "aarav@example.com", 25, new BigDecimal("65000"), it));
                employees.save(new Employee("Rohan Patil", "rohan@example.com", 32, new BigDecimal("82000"), it));
                employees.save(new Employee("Kiran Kumar", "kiran@example.com", 24, new BigDecimal("45000"), it));
                employees.save(new Employee("Priya Das", "priya@example.com", 29, new BigDecimal("48000"), hr));
                employees.save(new Employee("Meera Nair", "meera@example.com", 35, new BigDecimal("72000"), hr));
                employees.save(new Employee("Sneha Rao", "sneha@example.com", 27, new BigDecimal("56000"), finance));
            }
        };
    }
}
