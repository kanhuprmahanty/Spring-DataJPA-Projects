package com.kpm.entitygraphfetching.repository;
import com.kpm.entitygraphfetching.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @EntityGraph(attributePaths = {"department"})
    @Query("select e from Employee e")
    List<Employee> findAllWithDepartment();

}
