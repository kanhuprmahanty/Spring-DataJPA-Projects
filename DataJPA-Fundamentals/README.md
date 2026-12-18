# 01-JPA-Fundamentals

A beginner-friendly Spring Boot project for practising the core concepts of JPA and Spring Data JPA.

## Included topics

- JPA, ORM and Hibernate overview
- `@Entity`, `@Table`, `@Id`, `@GeneratedValue`
- `@Column`, `@Transient`, `@Enumerated`
- Entity and repository basics
- CRUD operations using `JpaRepository`
- H2 in-memory database
- REST endpoints for trying the entity and repository
- SQL logging and schema generation

## Requirements

- JDK 17 or later
- Maven 3.6+
- IDE such as Eclipse, IntelliJ IDEA or VS Code

## Run the project

1. Extract the ZIP file.
2. Import the extracted folder as an existing Maven project.
3. Run `com.kpm.jpafundamentals.JpaFundamentalsApplication`.
4. The application starts at `http://localhost:8080`.

## Test the API

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get one product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

Example POST body:

```json
{
  "name": "Keyboard",
  "description": "Mechanical keyboard",
  "price": 2499.00,
  "status": "ACTIVE",
  "internalNote": "Practice field marked as transient"
}
```

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:jpadb`
- Username: `sa`
- Password: leave blank

## Suggested practice tasks

1. Change the entity's table and column names.
2. Try `GenerationType.IDENTITY` and `GenerationType.AUTO`.
3. Add validation constraints and test invalid input.
4. Add another entity and practise relationships in the next module.
5. Inspect the SQL printed in the application console.

## Project structure

```text
src/main/java/com/kpm/jpafundamentals/
├── JpaFundamentalsApplication.java
├── controller/ProductController.java
├── entity/Product.java
├── entity/ProductStatus.java
├── repository/ProductRepository.java
└── service/ProductService.java
src/main/resources/application.properties
```

This is a learning starter project, not a production-ready application.
