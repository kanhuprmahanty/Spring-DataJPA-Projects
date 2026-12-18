# Performance Optimization

Demonstrates DTO projections, batch fetching settings, pagination, avoiding N+1 queries with EntityGraph, and selecting only required columns.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `PerformanceOptimizationApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9116/api`
- H2 console: `http://localhost:9116/h2-console`
- JDBC URL: `jdbc:h2:mem:performanceoptimization`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates DTO projections, batch fetching settings, pagination, avoiding N+1 queries with EntityGraph, and selecting only required columns.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@Query("select new com.kpm.performance.dto.EmployeeSummary(e.id, e.name, e.department) from Employee e")
    List<EmployeeSummary> findAllSummaries();

    @EntityGraph(attributePaths = {"department"})
    @Query("select e from Employee e")
    List<Employee> findAllWithDepartment();
```

## API practice
```text
GET /api/employees
GET /api/employees/summary
GET /api/employees/with-department
Compare entity loading with DTO projection and inspect SQL output to understand query count and selected columns.
```

## Database
The project inserts sample employee records automatically at startup. Hibernate creates the in-memory schema on launch.

## Suggested practice
1. Run the application and test the endpoints using Postman.
2. Inspect the generated SQL in the console.
3. Change the sample data and observe the result.
4. Add one more endpoint related to this topic.
5. Read the service and repository code to understand where the transaction/query behavior is implemented.

## Important
This is an isolated learning project for this topic. Use a fresh port and H2 in-memory database so it can run independently from the other roadmap projects.


## Relationship setup
This module maps `Employee` to `Department` with `@ManyToOne(fetch = FetchType.LAZY)`. The `@EntityGraph(attributePaths = {"department"})` repository method fetches the associated department as part of the query, so you can compare it with the default lazy association behavior.
