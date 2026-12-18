package com.kpm.performanceoptimization.repository;
import com.kpm.performanceoptimization.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepository extends JpaRepository<Department, Long> {}
