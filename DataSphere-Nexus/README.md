# DataSphere Nexus

**A Docker-ready Full-Stack JPA Learning & Employee Management Dashboard**

DataSphere Nexus is a full-stack employee and department management application built to demonstrate practical **Spring Data JPA, Hibernate, and MySQL concepts** through real application workflows.

It combines a modern React interface with a Spring Boot REST API and a MySQL database. Instead of learning database concepts through isolated code examples, you can explore them through working features such as employee CRUD operations, dynamic filtering, pagination, sorting, auditing, and optimistic locking.

## Application Preview

### 1. Enterprise Dashboard

Overview of employee records, department statistics, average salary, backend connectivity, and workforce distribution.

![DataSphere Nexus Dashboard](frontend/docs/screenshots/01-dashboard-overview.webp)

### 2. Employee Directory

Search, filter, sort, and manage employee records with pagination and individual record actions.

![Employee Directory](frontend/docs/screenshots/02-employee-directory.webp)

### 3. Add Employee

Create employee records using a structured form with name, email, job title, annual salary, and department fields.

![Add Employee Form](frontend/docs/screenshots/03-add-employee-form.webp)

### 4. Employee Details Inspector

Inspect employee information, including employee ID, email, department, salary, record version, creator, and timestamps.

![Employee Details](frontend/docs/screenshots/04-employee-details-inspector.webp)

---

## Run the Complete Application with Docker

### Requirements

- Docker Desktop installed.
- Docker Desktop running.

**No local installation of Java, Maven, Node.js, or MySQL is required.**

### Start the application

1. Extract `DataSphere-Nexus.zip`.
2. Open a terminal inside the extracted `DataSphere-Nexus` directory.
3. Run:

```bash
docker compose up --build
```

4. Wait for the containers to finish starting.
5. Open the application in your browser.

### Application URLs

| Service | URL |
|---|---|
| Frontend | http://localhost:5173 |
| Backend API | http://localhost:8080/api/employees |
| Health Check | http://localhost:8080/actuator/health |

### Stop the application

Press `Ctrl + C` in the terminal, then run:

```bash
docker compose down
```

To stop the containers and permanently delete the saved MySQL data volume:

```bash
docker compose down -v
```

> **Warning:** `docker compose down -v` permanently deletes the local demo database volume. Your database records will be lost.

---

## Application Features

- Create, view, update, and delete employee records.
- Search employees by name or email.
- Filter employees by department and minimum salary.
- Sort records by employee name, salary, or department.
- Navigate through paginated employee records.
- View dashboard statistics and department summaries.
- Inspect employee details through a dedicated record inspector.
- Track creation and modification timestamps.
- View auditing information such as record creator.
- Demonstrate optimistic locking through the entity version field.
- Connect the React frontend with a Spring Boot REST API.
- Persist employee and department data in MySQL.

## Spring Data JPA Concepts Demonstrated

| JPA Topic | Implementation |
|---|---|
| Entity Mapping | `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column` |
| Relationships | `@ManyToOne` — Employee to Department |
| Repository | `JpaRepository`, `JpaSpecificationExecutor` |
| Pagination | `Pageable`, `PageRequest`, `Page` |
| Sorting | Dynamic `Sort` |
| Entity Lifecycle | `@PrePersist`, `@PreUpdate`, `@PostLoad` |
| Persistence Context | Managed entity updates in `@Transactional` service methods |
| Transactions | `@Transactional`, read-only dashboard query |
| Auditing | `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy` |
| Dynamic Queries | JPA `Specification` filters |
| Entity Graph | `@EntityGraph(attributePaths = "department")` |
| Caching | Spring Cache `@Cacheable`, `@CacheEvict` |
| Optimistic Locking | `@Version` |
| Performance | DTO projection, pagination, fetch graph |

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | React.js, JavaScript, Vite |
| UI | CSS, Responsive Design, Lucide Icons |
| Backend | Java, Spring Boot |
| ORM | Hibernate |
| Persistence | Spring Data JPA |
| Database | MySQL |
| API | REST API |
| Containerization | Docker, Docker Compose |

## Demo Database Configuration

The MySQL container initializes the application database and user automatically.

| Configuration | Value |
|---|---|
| Database | `datasphere_db` |
| Username | `datasphere` |
| Password | `datasphere123` |
| MySQL Port | `3306` |

The application initializes demo departments and employee records on first startup. Database records persist in a Docker volume.

**Note:** These are demonstration credentials for local development only.

## Project Structure

```text
DataSphere-Nexus/
│
├── docker-compose.yml
├── README.md
│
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
│
└── frontend/
    ├── Dockerfile
    ├── nginx.conf
    ├── package.json
    ├── index.html
    │
    ├── docs/
    │   └── screenshots/
    │       ├── 01-dashboard-overview.webp
    │       ├── 02-employee-directory.webp
    │       ├── 03-add-employee-form.webp
    │       └── 04-employee-details-inspector.webp
    │
    └── src/
        ├── App.jsx
        ├── api.js
        ├── main.jsx
        └── styles.css
```

## Learning Objectives

This project provides practical exposure to:

- Building RESTful applications using Spring Boot.
- Mapping Java entities to relational database tables.
- Managing entity relationships with Spring Data JPA.
- Understanding Hibernate and the persistence context.
- Implementing transaction management and auditing.
- Writing dynamic database queries.
- Handling pagination, sorting, and filtering.
- Understanding optimistic locking and entity versioning.
- Integrating React with a Spring Boot backend.
- Running a multi-container application using Docker Compose.

## Important Notes

DataSphere Nexus is a local learning and demonstration application, not a production deployment.

- Authentication and authorization are not included.
- Database credentials are intended only for local demonstration.
- The application is designed to run using Docker Desktop on Windows, macOS, and Linux.

---

**DataSphere Nexus**  
*Full-Stack Employee Management & Spring Data JPA Learning Platform*
