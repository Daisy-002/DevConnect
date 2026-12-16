# DevConnect API - Lab 01 (Group A)

Java 17, Spring Boot 4.1.2, Spring Data JPA, PostgreSQL.

## Setup
1. Start PostgreSQL, then create the user and database:
   `CREATE USER devconnect_a WITH PASSWORD 'your_password';`
   `CREATE DATABASE devconnecta OWNER devconnect_a;`
2. `export DB_PASSWORD=your_password` (never committed)
3. `./mvnw spring-boot:run` - runs on http://localhost:8080, tables are created automatically.

## Endpoints
**Developers** `/api/v1/developers`: POST (201), GET all, GET `/{id}`, GET `/search?skill=`, PUT `/{id}`, PATCH `/{id}`
**Projects** `/api/v1/projects`: POST (201), GET all, GET `/{id}`, GET `/search?skill=`, GET `/developers/{id}`, PUT `/{id}`, PATCH `/{id}`

## Fields
- **Developer request (POST, PUT):** name, email, phoneNumber (+919876543210 format), bio, yearsOfExperience (0-60) are required. githubUrl, linkedinUrl and skills (list of names) are optional.
- **Developer PATCH:** same fields, all optional.
- **Developer response:** id, name, email, bio, githubUrl, linkedinUrl, yearsOfExperience, skills (names), activeProjectCount, createdAt, updatedAt.
- **Project request (POST, PUT):** title, description, ownerId (existing developer) are required. githubUrl and skills (list of names) are optional.
- **Project PATCH:** same fields, all optional.
- **Project response:** id, title, description, githubUrl, ownerId, skills (names), createdAt.

## Rules
- `id` and `createdAt` are set by the server. Entities are never returned directly.
- PUT replaces every field. PATCH: a missing field and a `null` field both mean "leave unchanged".
- New skill names are created automatically. Skill search ignores capital letters.
- 404 for an unknown id or ownerId. 409 for a duplicate developer email or phone. An empty list returns 200 with `[]`.
- Projects by developer returns the projects the developer owns.
- POST and PUT share one request DTO per module because their contracts are the same.

## Checks performed (Postman)
Create developer and project (201); GET count (activeProjectCount = 1); PATCH one field (others unchanged); PUT (skills replaced); skill search with a match and without a match; unknown id (404); duplicate email (409); projects by developer; project PATCH, PUT and search; unknown project (404); data survives an app restart.

