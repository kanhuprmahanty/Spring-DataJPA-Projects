# DataJPA-Repository-Interfaces

A Spring Boot practice project demonstrating the major Spring Data repository abstractions with separate sample entities.

## Repository interfaces covered

- `Repository<T, ID>` — marker interface; declare only the methods your repository needs.
- `CrudRepository<T, ID>` — basic CRUD operations.
- `ListCrudRepository<T, ID>` — CRUD operations that return `List` for collection results.
- `PagingAndSortingRepository<T, ID>` — paging and sorting operations.
- `JpaRepository<T, ID>` — JPA-specific repository operations, including flush and batch methods.
- Custom repository query methods.
- Custom repository fragments and implementation classes.

> In Spring Data 3.x, `JpaRepository` builds on the list-based CRUD and paging/sorting repository abstractions. The examples use separate entity types to make each interface easy to compare.

## Project examples

| Entity | Repository | What to practise |
|---|---|---|
| Student | `StudentRepository extends JpaRepository` | save, find, delete, flush |
| Book | `BookRepository extends CrudRepository` | basic CRUD contract |
| Course | `CourseRepository extends PagingAndSortingRepository` + `CourseCommandRepository extends CrudRepository` | `Pageable`, `Page`, `Sort`; separate write operations |
| Product | `ProductRepository extends ListCrudRepository` | list-returning CRUD methods |
| Student | `StudentLookupRepository extends Repository` | selectively declared methods |
| Student | `StudentRepository` + `StudentSearchRepository` | custom repository fragment |

## Requirements

- JDK 17+
- Maven 3.6+
- Eclipse, IntelliJ IDEA or VS Code

## Run

1. Extract the ZIP.
2. Import the extracted folder as an existing Maven project.
3. Run `com.kpm.repositoryinterfaces.RepositoryInterfacesApplication`.
4. Application URL: `http://localhost:8080`.

## API endpoints

### Student — JpaRepository
- `POST /api/students`
- `GET /api/students`
- `GET /api/students/{id}`
- `DELETE /api/students/{id}`
- `GET /api/students/search?name=an`

### Book — CrudRepository
- `POST /api/books`
- `GET /api/books`
- `GET /api/books/{id}`
- `DELETE /api/books/{id}`

### Course — PagingAndSortingRepository
- `POST /api/courses`
- `GET /api/courses?page=0&size=5&sortBy=title&direction=asc`

### Product — ListCrudRepository
- `POST /api/products`
- `GET /api/products`
- `GET /api/products/{id}`

Example student request:

```json
{
  "name": "Ananya Das",
  "email": "ananya@example.com"
}
```

Example book request:

```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch"
}
```

Example course request:

```json
{
  "title": "Spring Data JPA",
  "code": "SDJPA101"
}
```

Example product request:

```json
{
  "name": "Wireless Mouse",
  "price": 799.00
}
```

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:repositorydb`
- Username: `sa`
- Password: leave blank

## Suggested exercises

1. Compare the methods exposed by each repository interface.
2. Declare only `findById` and `findAll` in a repository extending `Repository`.
3. Try `Page`, `Slice`, `Pageable`, and `Sort`.
4. Add derived query methods such as `findByNameContainingIgnoreCase`.
5. Add a custom repository fragment with an `EntityManager` implementation.
6. Compare `saveAll`, `flush`, `saveAndFlush`, and batch delete methods on `JpaRepository`.
