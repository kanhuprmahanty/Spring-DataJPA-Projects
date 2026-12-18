# Spring Data JPA – JPQL and Native Queries

A practical Spring Boot project comparing JPQL and native SQL queries using Spring Data JPA.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- H2 in-memory database
- Maven

## Run the application
Run `JpqlNativeApplication.java` from Eclipse/IntelliJ, or execute `mvn spring-boot:run`.

- API base URL: `http://localhost:9096/api`
- H2 console: `http://localhost:9096/h2-console`
- JDBC URL: `jdbc:h2:mem:jpqldb`
- Username: `sa`
- Password: blank

## JPQL vs Native SQL

| JPQL | Native SQL |
|---|---|
| Uses entity class names | Uses database table names |
| Uses Java entity property names | Uses database column names |
| Database-independent in most cases | Can use database-specific SQL |
| Example: `from Employee e` | Example: `from employees` |
| Supports entity relationships | Uses explicit SQL joins |

## Topics demonstrated

1. Named parameters with `@Param`.
2. Positional parameters such as `?1`.
3. Filtering and ordering using JPQL.
4. `LIKE`, `LOWER`, and `CONCAT` expressions.
5. Navigating entity relationships with `e.department.name`.
6. `JOIN FETCH` for loading related data.
7. Aggregate functions: `COUNT` and `AVG`.
8. DTO constructor projection using `select new`.
9. JPQL pagination with `Pageable`.
10. Native SQL using `nativeQuery = true`.
11. Native pagination with an explicit `countQuery`.
12. Update query with `@Modifying` and `@Transactional`.

## API examples

| Method | Endpoint | Demonstrates |
|---|---|---|
| GET | `/api/employees` | All employees |
| GET | `/api/employees/jpql/high-salary?minimum=60000` | JPQL named parameter |
| GET | `/api/employees/jpql/search?keyword=ar` | JPQL LIKE |
| GET | `/api/employees/jpql/department/IT` | JPQL relationship navigation |
| GET | `/api/employees/jpql/1/with-department` | JPQL JOIN FETCH |
| GET | `/api/employees/jpql/summary/IT` | DTO projection |
| GET | `/api/employees/jpql/page?minimum=40000&page=0&size=3` | JPQL pagination |
| GET | `/api/employees/native/high-salary?minimum=60000` | Native SQL |
| GET | `/api/employees/native/department/IT?page=0&size=3` | Native SQL pagination |
| GET | `/api/reports/department-count/IT` | JPQL COUNT |
| GET | `/api/reports/average-salary` | JPQL AVG |
| GET | `/api/reports/native/age-count?minimumAge=25` | Native SQL COUNT |
| PATCH | `/api/departments/IT/salary-increase?amount=1500` | JPQL update |

## Important notes

- JPQL queries refer to `Employee`, `Department`, `salary`, and `department`; they do not refer to `employees`, `departments`, or `department_id`.
- Native SQL queries refer to actual database objects such as `employees`, `departments`, and `department_id`.
- The DTO constructor expression must use the fully qualified DTO class name and match its constructor argument order and types.
- Native pagination commonly needs a `countQuery` so Spring Data can calculate total pages.
- `@Modifying` should be used for JPQL update/delete statements. Execute them inside a transaction.
- `JOIN FETCH` is useful when the query needs the associated department immediately.

## Suggested practice

1. Write a JPQL query to find employees between two salary values.
2. Write a native SQL query to find employees whose email ends with `example.com`.
3. Add a JPQL query that groups employees by department.
4. Compare a normal join with `JOIN FETCH`.
5. Try the same filter in JPQL and native SQL and compare the results.
