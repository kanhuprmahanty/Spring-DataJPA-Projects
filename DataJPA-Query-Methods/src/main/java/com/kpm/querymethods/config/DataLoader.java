package com.kpm.querymethods.config;

import com.kpm.querymethods.entity.Employee;
import com.kpm.querymethods.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadEmployees(EmployeeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Employee("Aarav Sharma", "aarav@example.com", "IT", 25, new BigDecimal("65000"), true));
                repository.save(new Employee("Priya Das", "priya@example.com", "HR", 29, new BigDecimal("48000"), true));
                repository.save(new Employee("Rohan Patil", "rohan@example.com", "IT", 32, new BigDecimal("82000"), true));
                repository.save(new Employee("Sneha Rao", "sneha@example.com", "Finance", 27, new BigDecimal("56000"), false));
                repository.save(new Employee("Kiran Kumar", "kiran@example.com", "IT", 24, new BigDecimal("45000"), true));
                repository.save(new Employee("Meera Nair", "meera@example.com", "HR", 35, new BigDecimal("72000"), true));
            }
        };
    }
}
