# JPA Auditing

Demonstrates @EnableJpaAuditing, @EntityListeners(AuditingEntityListener.class), @CreatedDate, @LastModifiedDate, @CreatedBy, and @LastModifiedBy.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `JpaAuditingApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9111/api`
- H2 console: `http://localhost:9111/h2-console`
- JDBC URL: `jdbc:h2:mem:jpaauditing`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates @EnableJpaAuditing, @EntityListeners(AuditingEntityListener.class), @CreatedDate, @LastModifiedDate, @CreatedBy, and @LastModifiedBy.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@CreatedDate
    @Column(updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @CreatedBy
    @Column(updatable = false)
    private String createdBy;

    @LastModifiedBy
    private String updatedBy;
```

## API practice
```text
POST /api/employees
GET /api/employees
PUT /api/employees/{id}?name=Changed
Created/updated timestamps and auditor names are populated automatically. Demo auditor is configured as "system-user".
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
