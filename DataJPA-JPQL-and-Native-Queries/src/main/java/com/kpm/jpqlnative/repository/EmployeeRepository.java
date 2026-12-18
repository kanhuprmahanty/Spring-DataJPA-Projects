package com.kpm.jpqlnative.repository;

import com.kpm.jpqlnative.dto.EmployeeSummary;
import com.kpm.jpqlnative.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // JPQL uses entity names and Java property names (Employee, salary), not SQL table names.
    @Query("select e from Employee e where e.salary > :minimum order by e.salary desc")
    List<Employee> findEmployeesAboveSalary(@Param("minimum") BigDecimal minimum);

    // Positional parameter example: ?1 represents the first method argument.
    @Query("select e from Employee e where e.age >= ?1")
    List<Employee> findEmployeesAtLeastThisAge(Integer age);

    // LIKE search with a named parameter.
    @Query("select e from Employee e where lower(e.name) like lower(concat('%', :keyword, '%'))")
    List<Employee> searchByName(@Param("keyword") String keyword);

    // JPQL association navigation through e.department.name.
    @Query("select e from Employee e where e.department.name = :departmentName")
    List<Employee> findByDepartmentName(@Param("departmentName") String departmentName);

    // JOIN FETCH loads the related department with each employee in this query.
    @Query("select e from Employee e join fetch e.department where e.id = :id")
    Optional<Employee> findWithDepartment(@Param("id") Long id);

    // Aggregate functions: COUNT and AVG.
    @Query("select count(e) from Employee e where e.department.name = :departmentName")
    long countInDepartment(@Param("departmentName") String departmentName);

    @Query("select avg(e.salary) from Employee e")
    BigDecimal findAverageSalary();

    // DTO constructor projection. Constructor argument order/types must match the DTO.
    @Query("select new com.kpm.jpqlnative.dto.EmployeeSummary(e.id, e.name, e.email, e.salary, d.name) " +
           "from Employee e join e.department d where d.name = :departmentName")
    List<EmployeeSummary> findSummaries(@Param("departmentName") String departmentName);

    // JPQL pagination. Spring Data adds paging/sorting clauses.
    @Query("select e from Employee e where e.salary >= :minimum")
    Page<Employee> findByMinimumSalary(@Param("minimum") BigDecimal minimum, Pageable pageable);

    // Native SQL uses physical table/column names, not entity/property names.
    @Query(value = "select * from employees where salary >= :minimum order by salary desc",
           nativeQuery = true)
    List<Employee> findByMinimumSalaryNative(@Param("minimum") BigDecimal minimum);

    @Query(value = "select e.* from employees e join departments d on e.department_id = d.id " +
                   "where lower(d.name) = lower(:departmentName)",
           countQuery = "select count(*) from employees e join departments d on e.department_id = d.id " +
                        "where lower(d.name) = lower(:departmentName)",
           nativeQuery = true)
    Page<Employee> findByDepartmentNative(@Param("departmentName") String departmentName, Pageable pageable);

    // Native aggregate query. The returned value is a scalar.
    @Query(value = "select count(*) from employees where age >= :minimumAge", nativeQuery = true)
    long countAgeAtLeastNative(@Param("minimumAge") int minimumAge);

    // Modifying query: call from a @Transactional service method.
    @Modifying
    @Query("update Employee e set e.salary = e.salary + :increment where e.department.name = :departmentName")
    int increaseDepartmentSalaries(@Param("departmentName") String departmentName,
                                   @Param("increment") BigDecimal increment);
}
