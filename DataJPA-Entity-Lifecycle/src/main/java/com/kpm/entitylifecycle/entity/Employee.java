package com.kpm.entitylifecycle.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true) private String email;
    private String department;
    private BigDecimal salary;
    
    @PrePersist public void beforeInsert() { System.out.println("JPA @PrePersist: " + name); }
    @PostPersist public void afterInsert() { System.out.println("JPA @PostPersist: " + id); }
    @PostLoad public void afterLoad() { System.out.println("JPA @PostLoad: " + id); }
    @PreUpdate public void beforeUpdate() { System.out.println("JPA @PreUpdate: " + id); }
    @PostUpdate public void afterUpdate() { System.out.println("JPA @PostUpdate: " + id); }
    @PreRemove public void beforeRemove() { System.out.println("JPA @PreRemove: " + id); }
    @PostRemove public void afterRemove() { System.out.println("JPA @PostRemove: " + id); }

    protected Employee() {}
    public Employee(String name, String email, String department, BigDecimal salary) {
        this.name=name; this.email=email; this.department=department; this.salary=salary;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public BigDecimal getSalary() { return salary; }
    public void setName(String name) { this.name=name; }
    public void setEmail(String email) { this.email=email; }
    public void setDepartment(String department) { this.department=department; }
    public void setSalary(BigDecimal salary) { this.salary=salary; }
    
}
