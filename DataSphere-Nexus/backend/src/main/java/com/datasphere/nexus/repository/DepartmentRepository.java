package com.datasphere.nexus.repository;

import com.datasphere.nexus.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
