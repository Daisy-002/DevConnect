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

## Checks performed (request checklist)
Base URL `http://localhost:8080`, body type raw JSON. Run in this order.

| # | Request | Body | Expected |
|---|---|---|---|
| 1 | POST `/api/v1/developers` | `{"name":"Abc","email":"abc@example.com","phoneNumber":"+919876543210","bio":"CS student","githubUrl":"https://github.com/abc-00","linkedinUrl":"https://www.linkedin.com/in/abc","yearsOfExperience":1,"skills":["Java","Spring"]}` | 201, id and 2 skills |
| 2 | GET `/api/v1/developers` | - | 200, list |
| 3 | POST `/api/v1/projects` | `{"title":"DevConnect","description":"API for developers","githubUrl":"https://github.com/abc-00/devconnect","ownerId":1,"skills":["Java","Postgres"]}` | 201, ownerId 1 |
| 4 | GET `/api/v1/developers/1` | - | 200, activeProjectCount 1 |
| 5 | PATCH `/api/v1/developers/1` | `{"bio":"Aspiring founder"}` | 200, only bio changed, updatedAt newer |
| 6 | PUT `/api/v1/developers/1` | `{"name":"Abc","email":"abc@example.com","phoneNumber":"+919876543210","bio":"Replaced by PUT","githubUrl":"https://github.com/abc-00","linkedinUrl":"https://www.linkedin.com/in/abc","yearsOfExperience":2,"skills":["Java"]}` | 200, skills only Java |
| 7 | GET `/api/v1/developers/search?skill=java` | - | 200, developer found |
| 8 | GET `/api/v1/developers/search?skill=spring` | - | 200, `[]` |
| 9 | GET `/api/v1/developers/999` | - | 404 |
| 10 | POST `/api/v1/developers` (same body as 1) | same as 1 | 409 |
| 11 | GET `/api/v1/projects` and `/api/v1/projects/1` | - | 200 |
| 12 | GET `/api/v1/projects/developers/1` | - | 200, the owned project |
| 13 | PATCH `/api/v1/projects/1` | `{"title":"DevConnect API"}` | 200, only title changed |
| 14 | GET `/api/v1/projects/search?skill=postgres` | - | 200, project found |
| 15 | PUT `/api/v1/projects/1` | `{"title":"DevConnect Final","description":"Replaced by PUT","githubUrl":"https://github.com/abc-00/devconnect","ownerId":1,"skills":["Java"]}` | 200, skills only Java |
| 16 | GET `/api/v1/projects/999` | - | 404 |
| 17 | Restart the app, then repeat GET developers/1 and projects/1 | - | data survives the restart |
