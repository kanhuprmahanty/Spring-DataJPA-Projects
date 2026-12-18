package com.kpm.querymethods.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String department;
    private Integer age;
    private BigDecimal salary;
    private boolean active;

    protected Employee() {}

    public Employee(String name, String email, String department, Integer age,
                    BigDecimal salary, boolean active) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
        this.salary = salary;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public Integer getAge() { return age; }
    public BigDecimal getSalary() { return salary; }
    public boolean isActive() { return active; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }
    public void setAge(Integer age) { this.age = age; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public void setActive(boolean active) { this.active = active; }
}
