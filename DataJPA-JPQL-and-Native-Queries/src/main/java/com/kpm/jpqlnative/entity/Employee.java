package com.kpm.jpqlnative.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private Integer age;
    private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    protected Employee() {}

    public Employee(String name, String email, Integer age, BigDecimal salary, Department department) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
    public BigDecimal getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(Integer age) { this.age = age; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public void setDepartment(Department department) { this.department = department; }
}
