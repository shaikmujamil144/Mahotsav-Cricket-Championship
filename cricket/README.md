# Mahotsav Cricket Championship Management System

A comprehensive Spring Boot application for managing cricket tournaments, teams, players, matches, and statistics for the Mahotsav Cricket Championship.

## Features

### Core Features
- **Team Management**: Register teams from different institutes (VFSTR, VLITS, VPC)
- **Player Management**: Add 13-15 players per team with complete details
- **Pool Assignment**: Batch teams into pools of eight
- **Validation**: Ensure players belong to only one team
- **Institute-wise Viewing**: View registered teams by institute
- **Draw Sheets**: Generate draw sheets for qualifier pools
- **Promotion Tracking**: Display promotion results for top teams

### New Advanced Features
- **Match Management**: Schedule, track, and manage cricket matches with live scoring
- **Tournament System**: Create and manage multiple tournaments with different formats
- **Player Statistics**: Comprehensive batting, bowling, and fielding statistics tracking
- **Dashboard Analytics**: Real-time statistics and insights
- **Search & Filter**: Advanced search capabilities for players and teams
- **Excel Export**: Export teams and players data to Excel format
- **Email Notifications**: Automated email notifications for matches and registrations
- **API Documentation**: Interactive Swagger UI for API testing
- **Health Monitoring**: Spring Boot Actuator for application monitoring
- **Lombok Integration**: Reduced boilerplate code for cleaner entities

## Technology Stack

- **Backend**: Spring Boot 3.5.6
- **Database**: MySQL
- **ORM**: Hibernate/JPA
- **Java Version**: 21
- **Build Tool**: Maven
- **Documentation**: Swagger/OpenAPI 3
- **Monitoring**: Spring Boot Actuator
- **Email**: Spring Mail
- **Excel Export**: Apache POI
- **Code Simplification**: Lombok

## Prerequisites

- Java 21 or higher
- MySQL Server
- Maven

## Setup Instructions

### 1. Database Setup

Create a MySQL database or let the application create it automatically:

```sql
CREATE DATABASE cricket_management;
```

### 2. Configure Database

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cricket_management?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run

```bash
# Build the project
mvnw clean install

# Run the application
mvnw spring-boot:run
```

The application will start on `http://localhost:8078`

### 4. Access Swagger UI

Open your browser and navigate to:
```
http://localhost:8078/swagger-ui.html
```

### 5. Configure Email (Optional)

Update email settings in `application.properties`:
```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

## API Endpoints

### Team Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/teams` | Create a new team |
| GET | `/api/teams` | Get all teams |
| GET | `/api/teams/{id}` | Get team by ID |
| GET | `/api/teams/institute/{instituteName}` | Get teams by institute |
| PUT | `/api/teams/{id}` | Update team details |
| DELETE | `/api/teams/{id}` | Delete a team |
| PUT | `/api/teams/{id}/pool` | Assign team to pool |
| GET | `/api/teams/pool/{poolNumber}` | Get teams by pool number |
| PUT | `/api/teams/{id}/promote` | Promote team to main championship |
| GET | `/api/teams/promoted` | Get all promoted teams |

### Player Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/players/team/{teamId}` | Add player to team |
| GET | `/api/players` | Get all players |
| GET | `/api/players/{id}` | Get player by ID |
| GET | `/api/players/team/{teamId}` | Get players by team |
| PUT | `/api/players/{id}` | Update player details |
| DELETE | `/api/players/{id}` | Delete a player |

### Match Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/matches` | Create a new match |
| GET | `/api/matches` | Get all matches |
| GET | `/api/matches/{id}` | Get match by ID |
| GET | `/api/matches/team/{teamId}` | Get matches by team |
| GET | `/api/matches/status/{status}` | Get matches by status |
| GET | `/api/matches/pool/{poolNumber}` | Get matches by pool |
| GET | `/api/matches/upcoming` | Get upcoming matches |
| PUT | `/api/matches/{id}` | Update match details |
| PUT | `/api/matches/{id}/score` | Update match score |
| PUT | `/api/matches/{matchId}/winner/{winnerId}` | Declare match winner |
| DELETE | `/api/matches/{id}` | Delete a match |

### Tournament Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tournaments` | Create a new tournament |
| GET | `/api/tournaments` | Get all tournaments |
| GET | `/api/tournaments/{id}` | Get tournament by ID |
| GET | `/api/tournaments/status/{status}` | Get tournaments by status |
| PUT | `/api/tournaments/{id}` | Update tournament |
| POST | `/api/tournaments/{tournamentId}/teams/{teamId}` | Add team to tournament |
| DELETE | `/api/tournaments/{tournamentId}/teams/{teamId}` | Remove team from tournament |
| DELETE | `/api/tournaments/{id}` | Delete tournament |

### Player Statistics Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/statistics/player/{playerId}` | Create/update player statistics |
| GET | `/api/statistics/player/{playerId}` | Get player statistics |
| GET | `/api/statistics/top-batsmen?limit=10` | Get top batsmen |
| GET | `/api/statistics/top-bowlers?limit=10` | Get top bowlers |
| GET | `/api/statistics/top-fielders?limit=10` | Get top fielders |
| DELETE | `/api/statistics/player/{playerId}` | Delete player statistics |

### Search Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/search/players/name/{name}` | Search players by name |
| GET | `/api/search/players/branch/{branch}` | Search players by branch |
| GET | `/api/search/players/year/{year}` | Search players by year |
| GET | `/api/search/players/registration/{regNumber}` | Find player by registration |
| GET | `/api/search/teams/name/{name}` | Search teams by name |

### Export Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/export/teams` | Export all teams to Excel |
| GET | `/api/export/players` | Export all players to Excel |
| GET | `/api/export/team/{teamId}/players` | Export team players to Excel |

### Dashboard Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/stats` | Get dashboard statistics |

### Monitoring Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/actuator/health` | Application health status |
| GET | `/actuator/info` | Application information |
| GET | `/actuator/metrics` | Application metrics |

## Sample API Requests

### Create a Team

```json
POST /api/teams
{
  "teamName": "VFSTR Warriors",
  "instituteName": "VFSTR",
  "captain": "John Doe",
  "viceCaptain": "Jane Smith"
}
```

### Add a Player

```json
POST /api/players/team/1
{
  "name": "Rahul Kumar",
  "registrationNumber": "21BCE1234",
  "year": 2,
  "branch": "CSE",
  "section": "A",
  "mobileNumber": "9876543210"
}
```

### Assign Team to Pool

```json
PUT /api/teams/1/pool
{
  "poolNumber": 1
}
```

## Business Rules

1. Each team must have 13-15 registered players
2. Each player can belong to only one team (validated by unique registration number)
3. Teams can be from VFSTR, VLITS, or VPC institutes
4. Teams are batched into pools of eight for qualifiers
5. Top teams from each pool are promoted to main championship

## Database Schema

### Teams Table
- id (Primary Key)
- team_name (Unique)
- institute_name
- captain
- vice_captain
- pool_number
- promoted (Boolean)

### Players Table
- id (Primary Key)
- name
- registration_number (Unique)
- year
- branch
- section
- mobile_number
- team_id (Foreign Key)

## Error Handling

The application includes global exception handling for:
- Validation errors
- Duplicate entries
- Not found errors
- Business rule violations

## Testing

You can test the API using:
- Postman
- cURL
- Any REST client

Example cURL command:
```bash
curl -X GET http://localhost:8080/api/teams
```

## Key Features Implemented

### 1. Match Management System
- Schedule matches between teams
- Track match status (Scheduled, In Progress, Completed, Cancelled, Postponed)
- Record scores, wickets, and overs for both teams
- Declare winners
- Filter matches by status, pool, or team

### 2. Tournament Management
- Create multiple tournaments
- Track tournament status (Upcoming, Registration Open, In Progress, Completed)
- Add/remove teams from tournaments
- Set entry fees and prize money
- Define tournament rules and descriptions

### 3. Player Statistics
- Comprehensive batting statistics (runs, centuries, strike rate, etc.)
- Detailed bowling statistics (wickets, economy, maiden overs, etc.)
- Fielding statistics (catches, run-outs, stumpings)
- Leaderboards for top batsmen, bowlers, and fielders

### 4. Dashboard Analytics
- Real-time statistics overview
- Total teams, players, and matches count
- Upcoming and completed matches tracking
- Active tournaments monitoring
- Pool distribution analysis

### 5. Search & Filter
- Search players by name, branch, year, or registration number
- Search teams by name or captain
- Advanced filtering capabilities

### 6. Excel Export
- Export all teams to Excel
- Export all players to Excel
- Export team-specific player lists

### 7. Email Notifications
- Match notifications
- Registration confirmations
- Tournament invitations

### 8. API Documentation
- Interactive Swagger UI at `/swagger-ui.html`
- Complete API documentation
- Try-it-out functionality for all endpoints

### 9. Health Monitoring
- Application health checks
- Performance metrics
- System information

## Future Enhancements

- Authentication and authorization (JWT/OAuth2)
- Frontend UI (React/Angular)
- Live match scoring interface
- Player performance analytics dashboard
- Mobile application
- Payment gateway integration
- Social media integration

## Author

Mahotsav Cricket Management Team

## License

This project is for educational purposes.
