package com.kpm.jpaauditing.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.math.BigDecimal;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true) private String email;
    private String department;
    private BigDecimal salary;
    
    @CreatedDate @Column(updatable=false) private java.time.Instant createdAt;
    @LastModifiedDate private java.time.Instant updatedAt;
    @CreatedBy @Column(updatable=false) private String createdBy;
    @LastModifiedBy private String updatedBy;

    @CreatedDate @Column(updatable=false) private java.time.Instant createdAt;
    @LastModifiedDate private java.time.Instant updatedAt;
    @CreatedBy @Column(updatable=false) private String createdBy;
    @LastModifiedBy private String updatedBy;
    public java.time.Instant getCreatedAt(){return createdAt;}
    public java.time.Instant getUpdatedAt(){return updatedAt;}
    public String getCreatedBy(){return createdBy;}
    public String getUpdatedBy(){return updatedBy;}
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
    
    public java.time.Instant getCreatedAt(){return createdAt;}
    public java.time.Instant getUpdatedAt(){return updatedAt;}
    public String getCreatedBy(){return createdBy;}
    public String getUpdatedBy(){return updatedBy;}

}
