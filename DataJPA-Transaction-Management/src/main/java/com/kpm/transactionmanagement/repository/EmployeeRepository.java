package com.kpm.transactionmanagement.repository;
import com.kpm.transactionmanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
