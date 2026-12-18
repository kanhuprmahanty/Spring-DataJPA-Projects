package com.kpm.paginationsorting.repository;
import com.kpm.paginationsorting.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
