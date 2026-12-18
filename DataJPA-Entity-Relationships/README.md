# DataJPA-Entity-Relationships

A practical Spring Boot project for learning JPA entity relationships using an in-memory H2 database.

## Relationships demonstrated

1. **One-to-One:** `Student` ↔ `StudentProfile`
   - Owning side: `StudentProfile`
   - Foreign key: `student_id` in `student_profiles`
   - Uses `@OneToOne`, `@JoinColumn`, and `mappedBy`

2. **One-to-Many / Many-to-One:** `Department` ↔ `Employee`
   - Owning side: `Employee`
   - Foreign key: `department_id` in `employees`
   - Uses `@OneToMany`, `@ManyToOne`, and `@JoinColumn`

3. **Many-to-Many:** `Student` ↔ `Course`
   - Owning side: `Student`
   - Join table: `student_courses`
   - Uses `@ManyToMany` and `@JoinTable`

Also covered:
- Unidirectional vs bidirectional mapping
- Owning side vs inverse side
- `mappedBy`
- `@JoinColumn` and `@JoinTable`
- Cascade types and `orphanRemoval`
- LAZY and EAGER fetch types
- Avoiding recursive JSON serialization with `@JsonIgnore`

## Requirements

- JDK 17+
- Maven 3.6+
- Eclipse, IntelliJ IDEA or VS Code

## Run

1. Extract the ZIP file.
2. Import it as an existing Maven project.
3. Run `com.kpm.relationships.EntityRelationshipsApplication`.
4. Base URL: `http://localhost:8080`.

## API endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | List departments |
| POST | `/api/employees` | Create employee linked to a department |
| GET | `/api/employees` | List employees |
| POST | `/api/students` | Create student |
| GET | `/api/students` | List students |
| POST | `/api/students/{studentId}/profile` | Create or replace student's profile |
| POST | `/api/courses` | Create course |
| POST | `/api/students/{studentId}/courses/{courseId}` | Enroll student in course |

### Example requests

Create department:

```json
{
  "name": "Engineering",
  "location": "Bengaluru"
}
```

Create employee (use an existing department ID):

```json
{
  "name": "Rahul Kumar",
  "email": "rahul@example.com",
  "department": {
    "id": 1
  }
}
```

Create student:

```json
{
  "name": "Ananya Das",
  "email": "ananya@example.com"
}
```

Create student profile:

```json
{
  "phoneNumber": "9876543210",
  "dateOfBirth": "2002-04-15"
}
```

Create course:

```json
{
  "title": "Spring Data JPA",
  "courseCode": "SDJPA101"
}
```

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:relationshipsdb`
- Username: `sa`
- Password: leave blank

## Important notes

- In a bidirectional relationship, the side containing `@JoinColumn` owns the relationship. Updating only the inverse collection does not update the foreign key.
- `mappedBy` refers to the Java field name on the owning entity, not the database column name.
- Cascade operations should be chosen according to lifecycle ownership. The examples use limited cascade settings and do not cascade removal from a department to employees.
- `orphanRemoval = true` is demonstrated for the one-to-one student profile.
- `@JsonIgnore` is used on inverse references to keep simple REST responses from recursing indefinitely. For production APIs, prefer DTOs and explicit response models.
- The many-to-many example is suitable for practising a simple join table. If the join itself needs attributes (such as enrollment date or grade), model it as a separate entity instead.

## Suggested exercises

1. Change the employee-department relationship to unidirectional and compare the mapping.
2. Add helper methods to keep both sides of a bidirectional relationship synchronized.
3. Experiment with `FetchType.LAZY` and `FetchType.EAGER`.
4. Test `CascadeType.PERSIST` and `CascadeType.MERGE`.
5. Replace the many-to-many mapping with a `StudentCourse` join entity.
6. Inspect the generated foreign keys and join table in the H2 console.
