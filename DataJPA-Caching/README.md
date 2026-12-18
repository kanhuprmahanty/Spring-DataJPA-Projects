# JPA Caching

Demonstrates Hibernate first-level persistence-context cache, optional second-level cache configuration concepts, and Spring Cache @Cacheable/@CacheEvict for service results.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `CachingApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9114/api`
- H2 console: `http://localhost:9114/h2-console`
- JDBC URL: `jdbc:h2:mem:caching`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates Hibernate first-level persistence-context cache, optional second-level cache configuration concepts, and Spring Cache @Cacheable/@CacheEvict for service results.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@Cacheable(value = "employees", key = "#id")
    public Employee findById(Long id) {
        System.out.println("Loading employee from repository...");
        return repository.findById(id).orElseThrow();
    }

    @CacheEvict(value = "employees", key = "#id")
    public void delete(Long id) {
        repository.deleteById(id);
    }
```

## API practice
```text
GET /api/employees/{id}  (call twice; second call uses Spring cache)
POST /api/employees
DELETE /api/employees/{id} (evicts cached entry)
This project demonstrates Spring's application-level cache, separate from Hibernate's first-level cache.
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
