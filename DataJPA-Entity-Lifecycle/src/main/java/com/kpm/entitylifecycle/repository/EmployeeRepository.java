package com.kpm.entitylifecycle.repository;
import com.kpm.entitylifecycle.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
