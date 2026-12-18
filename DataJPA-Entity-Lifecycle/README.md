# Entity Lifecycle

Demonstrates @PrePersist, @PostPersist, @PreUpdate, @PostUpdate, @PreRemove, @PostRemove, and @PostLoad lifecycle callbacks.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `EntityLifecycleApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9108/api`
- H2 console: `http://localhost:9108/h2-console`
- JDBC URL: `jdbc:h2:mem:entitylifecycle`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates @PrePersist, @PostPersist, @PreUpdate, @PostUpdate, @PreRemove, @PostRemove, and @PostLoad lifecycle callbacks.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@PrePersist
    public void beforeInsert() { System.out.println("Before insert: " + name); }
    @PostPersist
    public void afterInsert() { System.out.println("After insert: " + id); }
    @PostLoad
    public void afterLoad() { System.out.println("Loaded employee: " + id); }
    @PreUpdate
    public void beforeUpdate() { System.out.println("Before update: " + id); }
    @PostUpdate
    public void afterUpdate() { System.out.println("After update: " + id); }
    @PreRemove
    public void beforeDelete() { System.out.println("Before delete: " + id); }
    @PostRemove
    public void afterDelete() { System.out.println("After delete: " + id); }
```

## API practice
```text
POST /api/employees
GET /api/employees
PUT /api/employees/{id}?name=Updated
DELETE /api/employees/{id}
Watch the application console to observe lifecycle callback output.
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
