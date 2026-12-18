package com.kpm.persistencecontext.repository;
import com.kpm.persistencecontext.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
