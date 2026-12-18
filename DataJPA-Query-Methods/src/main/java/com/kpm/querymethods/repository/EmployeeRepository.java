package com.kpm.querymethods.repository;

import com.kpm.querymethods.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Derived query methods: Spring Data builds the query from the method name.
    List<Employee> findByDepartment(String department);
    List<Employee> findByDepartmentIgnoreCase(String department);
    List<Employee> findByNameContainingIgnoreCase(String keyword);
    List<Employee> findByAgeGreaterThan(Integer age);
    List<Employee> findByAgeBetween(Integer minAge, Integer maxAge);
    List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary);
    List<Employee> findByActiveTrue();
    List<Employee> findByDepartmentAndActiveTrue(String department);
    List<Employee> findByNameStartingWithIgnoreCase(String prefix);
    Optional<Employee> findByEmail(String email);
    boolean existsByEmail(String email);
    long countByDepartment(String department);
    List<Employee> findTop3ByOrderBySalaryDesc();
    List<Employee> findByDepartmentOrderByNameAsc(String department);
    Page<Employee> findByActiveTrue(Pageable pageable);

    // JPQL query: uses the Java entity and property names, not table/column names.
    @Query("select e from Employee e where e.salary >= :minimum order by e.salary desc")
    List<Employee> findHighEarners(@Param("minimum") BigDecimal minimum);

    // Native SQL query: uses the actual database table and column names.
    @Query(value = "select * from employees where lower(department) = lower(:dept)", nativeQuery = true)
    List<Employee> findByDepartmentNative(@Param("dept") String department);

    // Update/delete queries need @Modifying and a transaction at the service layer.
    @Modifying
    @Query("update Employee e set e.active = false where e.department = :dept")
    int deactivateDepartment(@Param("dept") String department);
}
