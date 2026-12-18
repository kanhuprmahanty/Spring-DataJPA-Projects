# Persistence Context

Demonstrates EntityManager, persist, find, merge, remove, flush, clear, detach, refresh, and first-level cache behavior.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `PersistenceContextApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9109/api`
- H2 console: `http://localhost:9109/h2-console`
- JDBC URL: `jdbc:h2:mem:persistencecontext`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates EntityManager, persist, find, merge, remove, flush, clear, detach, refresh, and first-level cache behavior.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Employee persistAndFind(String name, String email) {
        Employee employee = new Employee(name, email, "IT", 0);
        entityManager.persist(employee);       // transient -> managed
        entityManager.flush();                 // synchronize SQL now
        return entityManager.find(Employee.class, employee.getId()); // managed lookup
    }

    @Transactional
    public Employee detachAndMerge(Long id, String newName) {
        Employee employee = entityManager.find(Employee.class, id);
        entityManager.detach(employee);        // managed -> detached
        employee.setName(newName);
        return entityManager.merge(employee);  // detached state copied to managed instance
    }

    @Transactional
    public String clearContext(Long id) {
        entityManager.find(Employee.class, id);
        entityManager.clear();                 // detach every managed entity
        return "Persistence context cleared";
    }
```

## API practice
```text
POST /api/demo/persist?name=Alex&email=alex@example.com
PUT /api/demo/{id}/detach-merge?name=Updated
POST /api/demo/{id}/clear
GET /api/employees
The persistence context is scoped to the transaction; EntityManager operations are shown in the service.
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
