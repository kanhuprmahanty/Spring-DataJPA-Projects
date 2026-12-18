# Transaction Management

Demonstrates @Transactional, transaction boundaries, readOnly transactions, rollback on runtime exceptions, and propagation examples.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `TransactionManagementApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9110/api`
- H2 console: `http://localhost:9110/h2-console`
- JDBC URL: `jdbc:h2:mem:transactionmanagement`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates @Transactional, transaction boundaries, readOnly transactions, rollback on runtime exceptions, and propagation examples.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@Transactional
    public Employee create(Employee employee) {
        return repository.save(employee);
    }

    @Transactional(readOnly = true)
    public List<Employee> findAllReadOnly() {
        return repository.findAll();
    }

    @Transactional
    public Employee updateThenFail(Long id, String newName) {
        Employee employee = repository.findById(id).orElseThrow();
        employee.setName(newName);
        repository.save(employee);
        throw new IllegalStateException("Intentional failure: transaction should roll back");
    }
```

## API practice
```text
POST /api/employees
GET /api/employees
PUT /api/employees/{id}/rollback-test?name=Temporary
The rollback-test endpoint intentionally throws an exception; verify the old value remains in the database.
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
