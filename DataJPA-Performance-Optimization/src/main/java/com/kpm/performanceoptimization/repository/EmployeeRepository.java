package com.kpm.performanceoptimization.repository;
import com.kpm.performanceoptimization.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @EntityGraph(attributePaths = {"department"})
    @Query("select e from Employee e")
    List<Employee> findAllWithDepartment();

    @Query("select new com.kpm.performanceoptimization.dto.EmployeeSummary(e.id, e.name, e.department.name) from Employee e")
    List<com.kpm.performanceoptimization.dto.EmployeeSummary> findAllSummaries();

}
