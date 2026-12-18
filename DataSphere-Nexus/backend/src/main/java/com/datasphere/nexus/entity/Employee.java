package com.datasphere.nexus.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "employees", indexes = {
        @Index(name = "idx_employee_name", columnList = "name"),
        @Index(name = "idx_employee_department", columnList = "department_id")
})
@EntityListeners(AuditingEntityListener.class)
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 140)
    private String email;

    @Column(nullable = false, length = 40)
    private String role;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Version
    private Long version;

    @CreatedDate
    @Column(updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @CreatedBy
    @Column(updatable = false)
    private String createdBy;

    @LastModifiedBy
    private String updatedBy;

    protected Employee() {}

    public Employee(String name, String email, String role, BigDecimal salary, Department department) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.salary = salary;
        this.department = department;
    }

    @PrePersist
    void beforeInsert() { if (role == null || role.isBlank()) role = "Developer"; }

    @PreUpdate
    void beforeUpdate() { if (name != null) name = name.trim(); }

    @PostLoad
    void afterLoad() { /* lifecycle callback demonstration hook */ }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public BigDecimal getSalary() { return salary; }
    public Department getDepartment() { return department; }
    public Long getVersion() { return version; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public String getCreatedBy() { return createdBy; }
    public String getUpdatedBy() { return updatedBy; }

    public void update(String name, String email, String role, BigDecimal salary, Department department) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.salary = salary;
        this.department = department;
    }
}
