# Spring Data JPA – Query Methods

A beginner-friendly Spring Boot project demonstrating Spring Data JPA derived query methods, JPQL, native SQL, modifying queries, sorting, and pagination.

## Tech stack
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run
Open the project in Eclipse or IntelliJ and run `QueryMethodsApplication.java`, or run `mvn spring-boot:run` from the project directory.

Application: `http://localhost:9095`  
H2 console: `http://localhost:9095/h2-console`  
JDBC URL: `jdbc:h2:mem:querydb` | Username: `sa` | Password: (blank)

## Topics covered

### 1. Derived query methods
Examples in `EmployeeRepository`:
- `findByDepartment`
- `findByDepartmentIgnoreCase`
- `findByNameContainingIgnoreCase`
- `findByAgeGreaterThan`
- `findByAgeBetween`
- `findBySalaryGreaterThanEqual`
- `findByActiveTrue`
- `findByDepartmentAndActiveTrue`
- `findByNameStartingWithIgnoreCase`
- `findTop3ByOrderBySalaryDesc`
- `existsByEmail`, `countByDepartment`

### 2. JPQL and native SQL
- `@Query` with JPQL uses entity/property names.
- `nativeQuery = true` uses actual database table/column names.
- `@Param` binds named parameters.

### 3. Update query
`@Modifying` marks an update/delete query. The service method uses `@Transactional`.

### 4. Sorting and pagination
Uses `PageRequest`, `Pageable`, `Page`, and `Sort`.

## API examples

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/employees` | List all employees |
| POST | `/api/employees` | Create an employee |
| GET | `/api/employees/department/IT` | Derived query by department |
| GET | `/api/employees/search?name=ar` | Case-insensitive name contains |
| GET | `/api/employees/age-above/25` | Age greater than |
| GET | `/api/employees/high-earners?minimum=60000` | JPQL query |
| GET | `/api/employees/top-paid` | Top 3 by salary |
| GET | `/api/employees/active?page=0&size=3` | Pagination and sorting |
| PATCH | `/api/employees/deactivate/HR` | JPQL update query |

### POST example
`POST http://localhost:9095/api/employees`
```json
{
  "name": "Ananya Sen",
  "email": "ananya@example.com",
  "department": "IT",
  "age": 26,
  "salary": 60000,
  "active": true
}
```

## Suggested practice
1. Add `findByAgeLessThan` and test it.
2. Add an `OR` condition using `findByDepartmentOrActiveTrue`.
3. Add a JPQL query to find employees within a salary range.
4. Add a native SQL query to find employees by email domain.
5. Return the complete `Page<Employee>` metadata from the pagination endpoint.
