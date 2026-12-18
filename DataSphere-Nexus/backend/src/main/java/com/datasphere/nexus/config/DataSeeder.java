package com.datasphere.nexus.config;

import com.datasphere.nexus.entity.*;
import com.datasphere.nexus.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(DepartmentRepository departments, EmployeeRepository employees) {
        return args -> {
            if (departments.count() == 0) {
                Department engineering = departments.save(new Department("Engineering"));
                Department design = departments.save(new Department("Design"));
                Department product = departments.save(new Department("Product"));
                Department operations = departments.save(new Department("Operations"));

                if (employees.count() == 0) {
                    employees.save(new Employee("Aarav Sharma", "aarav@datasphere.dev", "Java Developer", new BigDecimal("78000"), engineering));
                    employees.save(new Employee("Maya Iyer", "maya@datasphere.dev", "UI Designer", new BigDecimal("69000"), design));
                    employees.save(new Employee("Rohan Das", "rohan@datasphere.dev", "Product Analyst", new BigDecimal("72000"), product));
                    employees.save(new Employee("Ananya Rao", "ananya@datasphere.dev", "Backend Engineer", new BigDecimal("92000"), engineering));
                    employees.save(new Employee("Kabir Mehta", "kabir@datasphere.dev", "DevOps Engineer", new BigDecimal("88000"), operations));
                    employees.save(new Employee("Ishita Sen", "ishita@datasphere.dev", "UX Designer", new BigDecimal("65000"), design));
                    employees.save(new Employee("Vihaan Patel", "vihaan@datasphere.dev", "QA Engineer", new BigDecimal("61000"), engineering));
                    employees.save(new Employee("Diya Nair", "diya@datasphere.dev", "Product Manager", new BigDecimal("105000"), product));
                    employees.save(new Employee("Arjun Kapoor", "arjun@datasphere.dev", "Cloud Engineer", new BigDecimal("97000"), operations));
                    employees.save(new Employee("Sara Khan", "sara@datasphere.dev", "Business Analyst", new BigDecimal("74000"), product));
                    employees.save(new Employee("Neil Thomas", "neil@datasphere.dev", "Support Engineer", new BigDecimal("54000"), operations));
                }
            }
        };
    }
}
