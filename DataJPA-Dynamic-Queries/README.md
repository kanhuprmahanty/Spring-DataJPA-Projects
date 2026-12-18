# Dynamic Queries

Demonstrates Spring Data JPA Specifications, JpaSpecificationExecutor, Criteria predicates, and combining optional filters dynamically.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `DynamicQueriesApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9112/api`
- H2 console: `http://localhost:9112/h2-console`
- JDBC URL: `jdbc:h2:mem:dynamicqueries`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates Spring Data JPA Specifications, JpaSpecificationExecutor, Criteria predicates, and combining optional filters dynamically.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
public class EmployeeSpecifications {
    public static Specification<Employee> departmentEquals(String department) {
        return (root, query, cb) -> department == null || department.isBlank()
            ? cb.conjunction() : cb.equal(root.get("department"), department);
    }
    public static Specification<Employee> nameContains(String keyword) {
        return (root, query, cb) -> keyword == null || keyword.isBlank()
            ? cb.conjunction() : cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%");
    }
    public static Specification<Employee> minimumSalary(BigDecimal minimum) {
        return (root, query, cb) -> minimum == null
            ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("salary"), minimum);
    }
```

## API practice
```text
GET /api/employees/search?department=IT&name=ar&minimumSalary=50000
GET /api/employees/search?page=0&size=5
Any combination of query parameters can be supplied; omitted filters are ignored.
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
