package com.kpm.jpaauditing.repository;
import com.kpm.jpaauditing.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
