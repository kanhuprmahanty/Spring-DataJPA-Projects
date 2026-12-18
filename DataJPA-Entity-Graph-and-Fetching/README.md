# Entity Graph and Fetching

Demonstrates LAZY/EAGER fetching, @EntityGraph(attributePaths=...), fetch joins, and avoiding N+1 queries when reading related entities.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `EntityGraphFetchingApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9113/api`
- H2 console: `http://localhost:9113/h2-console`
- JDBC URL: `jdbc:h2:mem:entitygraphfetching`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates LAZY/EAGER fetching, @EntityGraph(attributePaths=...), fetch joins, and avoiding N+1 queries when reading related entities.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@EntityGraph(attributePaths = {"department"})
    @Query("select e from Employee e")
    List<Employee> findAllWithDepartment();

    @EntityGraph(attributePaths = {"department"})
    Optional<Employee> findWithDepartmentById(Long id);
```

## API practice
```text
GET /api/employees
GET /api/employees/with-department
GET /api/employees/{id}/with-department
Compare SQL output with spring.jpa.show-sql=true to observe how the department association is fetched.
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
