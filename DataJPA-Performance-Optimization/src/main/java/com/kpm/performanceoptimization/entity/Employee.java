package com.kpm.performanceoptimization.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true) private String email;
    private BigDecimal salary;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="department_id")
    private Department department;

    protected Employee() {}
    public Employee(String name, String email, Department department, BigDecimal salary) {
        this.name=name; this.email=email; this.department=department; this.salary=salary;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public BigDecimal getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public void setName(String name) { this.name=name; }
    public void setEmail(String email) { this.email=email; }
    public void setSalary(BigDecimal salary) { this.salary=salary; }
    public void setDepartment(Department department) { this.department=department; }
}
