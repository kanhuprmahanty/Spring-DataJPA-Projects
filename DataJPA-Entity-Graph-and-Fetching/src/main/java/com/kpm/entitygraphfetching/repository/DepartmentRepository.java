package com.kpm.entitygraphfetching.repository;
import com.kpm.entitygraphfetching.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepository extends JpaRepository<Department, Long> {}
