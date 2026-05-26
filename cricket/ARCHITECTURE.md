# Project Architecture

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT LAYER                            │
│  (Postman, cURL, Browser, Frontend Application)                │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ HTTP Requests (JSON)
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      CONTROLLER LAYER                           │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  TeamController      │      │  PlayerController    │        │
│  │  @RestController     │      │  @RestController     │        │
│  │  /api/teams          │      │  /api/players        │        │
│  └──────────────────────┘      └──────────────────────┘        │
│           │                              │                      │
│           │ Handles HTTP Requests        │                      │
│           │ Returns HTTP Responses       │                      │
└───────────┼──────────────────────────────┼──────────────────────┘
            │                              │
            ▼                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       SERVICE LAYER                             │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  TeamService         │      │  PlayerService       │        │
│  │  @Service            │      │  @Service            │        │
│  │  Business Logic      │      │  Business Logic      │        │
│  │  - Validation        │      │  - Validation        │        │
│  │  - Pool Assignment   │      │  - Team Assignment   │        │
│  │  - Promotion         │      │  - Player Limits     │        │
│  └──────────────────────┘      └──────────────────────┘        │
│           │                              │                      │
│           │ Calls Repository Methods     │                      │
└───────────┼──────────────────────────────┼──────────────────────┘
            │                              │
            ▼                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    REPOSITORY LAYER                             │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  TeamRepository      │      │  PlayerRepository    │        │
│  │  @Repository         │      │  @Repository         │        │
│  │  extends JPA         │      │  extends JPA         │        │
│  │  - findByInstitute   │      │  - findByTeam        │        │
│  │  - findByPool        │      │  - findByBranch      │        │
│  │  - findPromoted      │      │  - existsByRegNo     │        │
│  └──────────────────────┘      └──────────────────────┘        │
│           │                              │                      │
│           │ JPA/Hibernate Operations     │                      │
└───────────┼──────────────────────────────┼──────────────────────┘
            │                              │
            ▼                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       ENTITY LAYER                              │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  Team                │      │  Player              │        │
│  │  @Entity             │      │  @Entity             │        │
│  │  - id                │      │  - id                │        │
│  │  - teamName          │      │  - name              │        │
│  │  - instituteName     │      │  - registrationNo    │        │
│  │  - captain           │      │  - year              │        │
│  │  - viceCaptain       │      │  - branch            │        │
│  │  - poolNumber        │      │  - section           │        │
│  │  - promoted          │      │  - mobileNumber      │        │
│  │  - players (List)    │◄─────│  - team (ManyToOne)  │        │
│  │    @OneToMany        │      │    @ManyToOne        │        │
│  └──────────────────────┘      └──────────────────────┘        │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ JDBC
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      DATABASE LAYER                             │
│                    MySQL Database                               │
│  ┌──────────────────────┐      ┌──────────────────────┐        │
│  │  teams table         │      │  players table       │        │
│  └──────────────────────┘      └──────────────────────┘        │
└─────────────────────────────────────────────────────────────────┘
```

## Exception Handling Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                    Exception Handling                           │
│                                                                 │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  GlobalExceptionHandler (@RestControllerAdvice)          │  │
│  │                                                          │  │
│  │  - RuntimeException → ErrorResponse (400)               │  │
│  │  - MethodArgumentNotValidException → Validation Errors  │  │
│  │  - Custom error messages with timestamps                │  │
│  └──────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

## Request Flow Example

### Creating a Team

```
1. Client sends POST request
   ↓
   POST /api/teams
   {
     "teamName": "VFSTR Warriors",
     "instituteName": "VFSTR",
     "captain": "John Doe",
     "viceCaptain": "Jane Smith"
   }

2. TeamController receives request
   ↓
   @PostMapping
   createTeam(@Valid @RequestBody Team team)

3. Validation occurs
   ↓
   - Check required fields
   - Validate constraints

4. TeamService processes
   ↓
   - Check if team name exists
   - Business logic validation

5. TeamRepository saves
   ↓
   - JPA save operation
   - Hibernate generates SQL

6. Database stores data
   ↓
   INSERT INTO teams ...

7. Response flows back
   ↓
   HTTP 201 Created
   {
     "id": 1,
     "teamName": "VFSTR Warriors",
     ...
   }
```

## Entity Relationships

```
┌─────────────────┐
│      Team       │
│  (Parent)       │
│                 │
│  - id           │
│  - teamName     │
│  - institute    │
│  - captain      │
│  - viceCaptain  │
│  - poolNumber   │
│  - promoted     │
└────────┬────────┘
         │
         │ @OneToMany
         │ (One team has many players)
         │
         ▼
┌─────────────────┐
│     Player      │
│  (Child)        │
│                 │
│  - id           │
│  - name         │
│  - regNumber    │
│  - year         │
│  - branch       │
│  - section      │
│  - mobile       │
│  - team_id (FK) │◄─── @ManyToOne
└─────────────────┘     (Many players belong to one team)
```

## Layered Architecture Benefits

### 1. Controller Layer
- **Responsibility**: Handle HTTP requests/responses
- **Benefits**: 
  - Clean API endpoints
  - Request/response mapping
  - HTTP status code management

### 2. Service Layer
- **Responsibility**: Business logic
- **Benefits**:
  - Reusable business rules
  - Transaction management
  - Complex operations

### 3. Repository Layer
- **Responsibility**: Data access
- **Benefits**:
  - Database abstraction
  - Query methods
  - CRUD operations

### 4. Entity Layer
- **Responsibility**: Data models
- **Benefits**:
  - Object-relational mapping
  - Relationships
  - Validation rules

## Design Patterns Used

1. **MVC Pattern**: Model-View-Controller (without View, REST API)
2. **Repository Pattern**: Data access abstraction
3. **Service Layer Pattern**: Business logic separation
4. **DTO Pattern**: ErrorResponse for error handling
5. **Dependency Injection**: Spring's @Autowired

## Key Technologies

```
┌─────────────────────────────────────────────────────────┐
│  Spring Boot 3.5.6                                      │
│  ├── Spring Web (REST API)                              │
│  ├── Spring Data JPA (ORM)                              │
│  ├── Spring Validation (Input validation)               │
│  └── Spring DevTools (Development)                      │
└─────────────────────────────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────────────────────┐
│  Hibernate (JPA Implementation)                         │
│  - Entity mapping                                       │
│  - Query generation                                     │
│  - Transaction management                               │
└─────────────────────────────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────────────────────┐
│  MySQL Connector                                        │
│  - JDBC driver                                          │
│  - Database connectivity                                │
└─────────────────────────────────────────────────────────┘
         │
         ▼
┌─────────────────────────────────────────────────────────┐
│  MySQL Database                                         │
│  - Data persistence                                     │
│  - Relational storage                                   │
└─────────────────────────────────────────────────────────┘
```

## Configuration Flow

```
application.properties
    │
    ├── Database Configuration
    │   ├── URL: jdbc:mysql://localhost:3306/cricket_management
    │   ├── Username: root
    │   └── Password: root
    │
    ├── JPA/Hibernate Configuration
    │   ├── DDL Auto: update
    │   ├── Show SQL: true
    │   └── Dialect: MySQLDialect
    │
    └── Server Configuration
        └── Port: 8080
```

## Security Considerations (Future Enhancements)

```
Future additions:
├── Spring Security
│   ├── Authentication
│   ├── Authorization
│   └── JWT tokens
├── CORS configuration
├── Input sanitization
└── SQL injection prevention (already handled by JPA)
```

---

This architecture follows **SOLID principles** and **clean code** practices for maintainability and scalability.
