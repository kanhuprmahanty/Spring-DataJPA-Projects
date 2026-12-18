# DataSphere Nexus

**A ready-to-run full-stack JPA learning dashboard** built with React, Spring Boot, Spring Data JPA, Hibernate, and MySQL.

DataSphere Nexus is a small employee database management app with a glassmorphic interface. It demonstrates database concepts through real working UI actions rather than isolated code examples.

## Run it (no project configuration required)

### Requirement
Install and start **Docker Desktop**. Make sure Docker Desktop is running.

### Start the complete application
1. Extract `DataSphere-Nexus.zip`.
2. Open a terminal in the extracted `DataSphere-Nexus` folder.
3. Run:

```bash
docker compose up --build
```

Wait until the containers finish starting. Then open:

- **Frontend:** http://localhost:5173
- **Backend API:** http://localhost:8080/api/employees
- **Health check:** http://localhost:8080/actuator/health

No need to install Java, Maven, Node.js, or MySQL locally. Docker builds and runs all three services.

### Stop the application
Press `Ctrl + C`, then run:

```bash
docker compose down
```

To stop and also delete the saved MySQL data:

```bash
docker compose down -v
```

> `down -v` permanently deletes the local demo database volume.

## What you can do in the app

- Create, view, edit, and delete employee records.
- Search by employee name or email.
- Filter by department and minimum salary.
- Sort by name, salary, or department.
- Navigate through paginated results.
- View dashboard statistics and department summaries.
- See created/updated timestamps and auditor details.
- Try optimistic locking using the entity version field.
- Use a details panel to inspect an employee record.

## JPA topics demonstrated

| Topic | Implementation |
|---|---|
| Entity mapping | `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column` |
| Relationships | `@ManyToOne` Employee → Department |
| Repository | `JpaRepository`, `JpaSpecificationExecutor` |
| Pagination | `Pageable`, `PageRequest`, `Page` |
| Sorting | Dynamic `Sort` |
| Entity lifecycle | `@PrePersist`, `@PreUpdate`, `@PostLoad` |
| Persistence context | Managed entity updates in `@Transactional` service methods |
| Transactions | `@Transactional`, read-only dashboard query |
| Auditing | `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy` |
| Dynamic queries | JPA `Specification` filters |
| Entity graph/fetching | `@EntityGraph(attributePaths = "department")` |
| Caching | Spring Cache `@Cacheable` and `@CacheEvict` |
| Locking | `@Version` optimistic locking |
| Performance | DTO projection, pagination, fetch graph |

## Demo database

The MySQL container creates the database and application user automatically:

- Database: `datasphere_db`
- Username: `datasphere`
- Password: `datasphere123`
- MySQL port: `3306`

The application seeds demo departments and employee records on first startup. MySQL data persists in a Docker volume.

## Project structure

```text
DataSphere-Nexus/
├── docker-compose.yml
├── README.md
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/com/datasphere/nexus/
│       ├── DataSphereApplication.java
│       ├── config/
│       ├── controller/
│       ├── dto/
│       ├── entity/
│       ├── repository/
│       └── service/
└── frontend/
    ├── Dockerfile
    ├── nginx.conf
    ├── package.json
    ├── index.html
    └── src/
        ├── App.jsx
        ├── api.js
        ├── main.jsx
        └── styles.css
```

## Notes

This is a local learning/demo application, not a production deployment. It intentionally uses simple demo credentials and does not include authentication. The app is configured for Docker Desktop on Windows, macOS, and Linux.
