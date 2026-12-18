package com.datasphere.nexus.repository;

import com.datasphere.nexus.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {
    @Override
    @EntityGraph(attributePaths = "department")
    Page<Employee> findAll(Specification<Employee> specification, Pageable pageable);

    @EntityGraph(attributePaths = "department")
    @Query("select e from Employee e where e.id = :id")
    Optional<Employee> findDetailedById(@Param("id") Long id);

    long countByDepartmentId(Long departmentId);
}
