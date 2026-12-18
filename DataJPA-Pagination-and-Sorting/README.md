# Pagination and Sorting

Demonstrates Page, Pageable, PageRequest, Sort, sorting by multiple fields, ascending/descending order, and paged REST responses.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Run `PaginationSortingApplication.java` from Eclipse/IntelliJ or execute `mvn spring-boot:run`.

- Base URL: `http://localhost:9107/api`
- H2 console: `http://localhost:9107/h2-console`
- JDBC URL: `jdbc:h2:mem:paginationsorting`
- Username: `sa`
- Password: blank

## Main concepts
Demonstrates Page, Pageable, PageRequest, Sort, sorting by multiple fields, ascending/descending order, and paged REST responses.

The main implementation is included in the repository/service/entity packages. The following key code pattern is central to this module:

```java
@GetMapping("/page")
    public Page<Employee> page(@RequestParam(defaultValue="0") int page,
                               @RequestParam(defaultValue="5") int size) {
        return repository.findAll(PageRequest.of(page, size, Sort.by("name").ascending()));
    }

    @GetMapping("/sort")
    public List<Employee> sort(@RequestParam(defaultValue="salary") String field,
                               @RequestParam(defaultValue="desc") String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(field).ascending() : Sort.by(field).descending();
        return repository.findAll(sort);
    }

    @GetMapping("/page-and-sort")
    public Page<Employee> pageAndSort(@RequestParam(defaultValue="0") int page,
                                      @RequestParam(defaultValue="5") int size,
                                      @RequestParam(defaultValue="salary") String field) {
        return repository.findAll(PageRequest.of(page, size, Sort.by(field).descending()));
    }
```

## API practice
```text
GET /api/employees/page?page=0&size=5
GET /api/employees/sort?field=salary&direction=desc
GET /api/employees/page-and-sort?page=0&size=3&field=name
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
