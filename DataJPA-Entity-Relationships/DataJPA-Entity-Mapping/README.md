# DataJPA-Entity-Mapping

A focused Spring Boot + Spring Data JPA project demonstrating common entity mapping annotations and reusable value objects.

## Topics covered

- `@Entity` and `@Table`
- `@Id` and `@GeneratedValue`
- `GenerationType.IDENTITY`, `AUTO`, `SEQUENCE`, and `TABLE` (strategy examples explained in comments; active entity uses IDENTITY)
- `@Column` options: name, nullable, unique, length, precision and scale
- `@Enumerated(EnumType.STRING)`
- `@Transient`
- `@Embedded` and `@Embeddable`
- `@AttributeOverride`
- `@Lob`
- `@Temporal` note: legacy annotation; use `LocalDate`, `LocalDateTime` and `Instant` for modern applications
- Repository-based save and read operations

## Requirements

- JDK 17+
- Maven 3.6+
- Eclipse, IntelliJ IDEA or VS Code

## Run

1. Extract the ZIP.
2. Import the folder as an existing Maven project.
3. Run `com.kpm.entitymapping.EntityMappingApplication`.
4. The API is available at `http://localhost:8080/api/students`.

## API endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/students` | Create a student |
| GET | `/api/students` | List students |
| GET | `/api/students/{id}` | Find student by ID |

Example POST body:

```json
{
  "name": "Aarav Sharma",
  "email": "aarav@example.com",
  "age": 22,
  "status": "ACTIVE",
  "address": {
    "street": "MG Road",
    "city": "Bengaluru",
    "postalCode": "560001"
  },
  "permanentAddress": {
    "street": "Station Road",
    "city": "Cuttack",
    "postalCode": "753001"
  },
  "profileNote": "This value is transient and is not stored"
}
```

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:entitydb`
- Username: `sa`
- Password: leave blank

## Important learning notes

- `@Transient` excludes a field from persistence; it is not the same as Java's `transient` keyword in every serialization context.
- `@Embedded` stores value-object fields in the owning entity's table.
- `@AttributeOverride` lets the same embeddable type map to different column names.
- `EnumType.STRING` stores enum names, avoiding ordinal-value problems if enum order changes.
- `@Lob` is demonstrated for a profile biography. For large files in production, consider object storage instead of storing file bytes in the relational database.
- The project uses `LocalDate` rather than deprecated/legacy `@Temporal`.

## Suggested exercises

1. Change the table and column names and inspect the generated schema.
2. Add `unique = true` to another column and test duplicate values.
3. Try changing the ID generation strategy and configure a matching database where needed.
4. Add a new embeddable value object such as `EmergencyContact`.
5. Compare the generated columns for `address` and `permanentAddress`.
