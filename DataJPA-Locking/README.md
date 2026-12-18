# JPA Locking

Demonstrates optimistic locking with @Version, pessimistic write locking with @Lock(LockModeType.PESSIMISTIC_WRITE), and concurrent update considerations.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `LockingApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9115/api`
- H2 console: `http://localhost:9115/h2-console`
- JDBC URL: `jdbc:h2:mem:locking`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates optimistic locking with @Version, pessimistic write locking with @Lock(LockModeType.PESSIMISTIC_WRITE), and concurrent update considerations.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@Version
    private Long version;
```

## API practice
```text
GET /api/employees/{id}
PUT /api/employees/{id}/salary?amount=70000
GET /api/employees/{id}/locked
The entity version is incremented during updates; concurrent stale updates can raise an optimistic locking exception.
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
