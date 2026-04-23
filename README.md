# Spring Data JPA Relationship Challenges

This repository contains five Spring Boot exercises focused on modeling and implementing JPA relationships with `@OneToOne` and `@ManyToMany`.

Each exercise lives in its own folder and explores a different real-world scenario using:

- Spring Boot
- Spring Data JPA
- H2 in-memory database
- REST APIs
- Layered architecture with Controller, Service, Repository, and DTOs

## Project Goal

The goal of this repository is to practice relational modeling with JPA in a hands-on way, covering:

- unidirectional and bidirectional `OneToOne`
- `ManyToMany` associations with join tables
- DTO-based API design
- JSON composition for nested responses
- serialization safety in bidirectional relationships
- lazy loading strategies without breaking the application

## Repository Structure

```text
.
├── exercise-01-person-document/
├── exercise-02-employee-address/
├── exercise-03-student-course/
├── exercise-04-playlist-song/
├── exercise-05-library-system/
└── README.md
```

## Exercises

### 1. Person and Document
**Relationship:** `OneToOne`

Build a registration system where each person has exactly one document, and each document belongs to only one person.

**Main goals**
- Create a `@OneToOne` relationship
- Save a person together with a document
- Fetch a person including document data
- Validate uniqueness on both sides of the relationship

### 2. Employee and Address
**Relationship:** Bidirectional `OneToOne`

Create a bidirectional mapping where an employee knows their address and the address knows its employee.

**Main goals**
- Understand ownership and `mappedBy`
- Avoid infinite JSON recursion using DTOs
- Save and retrieve bidirectional `OneToOne` data safely

### 3. Student and Course
**Relationship:** `ManyToMany`

Model student enrollment where one student can join many courses and one course can contain many students.

**Main goals**
- Use `@ManyToMany` with a join table
- Create students and courses
- Enroll a student in a course
- Retrieve a student with courses
- Retrieve a course with students

**Optional challenge**
- Prevent duplicate student-course links

### 4. Playlist and Song
**Relationship:** `ManyToMany` with pre-existing data

Create songs first, then build playlists by linking existing songs through their IDs.

**Main goals**
- Create songs independently
- Create an empty playlist
- Add existing songs to a playlist
- Fetch a playlist with all songs

**Extra challenge**
- Deleting a playlist must not delete songs from the system

### 5. Library System
**Relationship:** `OneToOne` + `ManyToMany`

Build a larger example combining multiple relationships in the same domain.

**Entities**
- `Book`
- `User`
- `Contact`

**Main goals**
- Create a user together with contact data
- Create books
- Loan a book to a user
- Fetch a user with:
  - personal data
  - contact data
  - borrowed books

**Learning focus**
- combining multiple JPA relationships
- composing nested JSON responses
- working with `LAZY` loading without runtime errors

## Recommended Architecture

Each exercise can follow the same structure:

```text
src/main/java/.../
├── api/controller
├── api/dto/request
├── api/dto/response
├── application/service
├── application/mapper
├── domain/entity
└── domain/repository
```

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Lombok
- Jakarta Validation

## Running the Project

1. Clone the repository:

```bash
git clone https://github.com/your-username/spring-data-jpa-relationship-challenges.git
```

2. Open the desired exercise folder in your IDE.

3. Run the Spring Boot application.

4. Access the H2 console if enabled:

```text
http://localhost:8080/h2-console
```

5. Use the configured JDBC URL from `application.properties`, typically something like:

```text
jdbc:h2:mem:testdb
```

## API Testing

You can test all endpoints with:

- Postman
- Insomnia
- Swagger

## What This Repository Demonstrates

- practical JPA relationship mapping
- clean separation between persistence and API contracts
- safer serialization with DTOs
- relationship ownership handling
- explicit join table design
- progressive complexity from simple to mixed-domain scenarios

## Suggested Repository Name

**Recommended:** `spring-data-jpa-relationship-challenges`

Other good options:

- `jpa-relationship-exercises`
- `spring-boot-jpa-mapping-lab`
- `hibernate-relationship-practice`

## License

This repository is intended for study and practice purposes.
