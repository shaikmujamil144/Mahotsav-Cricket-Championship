# Quick Start Guide

## Prerequisites Check

Before running the application, ensure you have:

1. ✅ **Java 21** installed
   ```bash
   java -version
   ```

2. ✅ **MySQL Server** running
   - Default port: 3306
   - Create database: `cricket_management` (or let the app create it)

3. ✅ **Maven** (included with project via mvnw)

## Step-by-Step Setup

### 1. Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 2. Build the Project

Open terminal in project directory and run:

```bash
# Windows
mvnw.cmd clean install

# Linux/Mac
./mvnw clean install
```

### 3. Run the Application

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### 4. Verify Application is Running

Open browser and navigate to:
```
http://localhost:8080/api/teams
```

You should see an empty array `[]` indicating the API is working.

## Testing the API

### Option 1: Using cURL

**Create a Team:**
```bash
curl -X POST http://localhost:8080/api/teams ^
  -H "Content-Type: application/json" ^
  -d "{\"teamName\":\"VFSTR Warriors\",\"instituteName\":\"VFSTR\",\"captain\":\"John Doe\",\"viceCaptain\":\"Jane Smith\"}"
```

**Get All Teams:**
```bash
curl http://localhost:8080/api/teams
```

### Option 2: Using Postman

1. Import the `Mahotsav_Cricket_API.postman_collection.json` file
2. Run the requests from the collection

### Option 3: Using Browser

For GET requests, simply open in browser:
- All teams: `http://localhost:8080/api/teams`
- Teams by institute: `http://localhost:8080/api/teams/institute/VFSTR`
- All players: `http://localhost:8080/api/players`

## Sample Workflow

### 1. Create Teams

```json
POST /api/teams
{
  "teamName": "VFSTR Warriors",
  "instituteName": "VFSTR",
  "captain": "John Doe",
  "viceCaptain": "Jane Smith"
}
```

### 2. Add Players (13-15 per team)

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

Repeat for 12-14 more players.

### 3. Assign Teams to Pools

```json
PUT /api/teams/1/pool
{
  "poolNumber": 1
}
```

### 4. View Teams by Institute

```
GET /api/teams/institute/VFSTR
```

### 5. View Pool Draw Sheets

```
GET /api/teams/pool/1
```

### 6. Promote Top Teams

```
PUT /api/teams/1/promote
```

### 7. View Promoted Teams

```
GET /api/teams/promoted
```

## Common Issues & Solutions

### Issue: Port 8080 already in use
**Solution:** Change port in `application.properties`:
```properties
server.port=8081
```

### Issue: Cannot connect to MySQL
**Solution:** 
- Verify MySQL is running
- Check username/password in `application.properties`
- Ensure database exists or `createDatabaseIfNotExist=true` is in URL

### Issue: Build fails
**Solution:**
```bash
mvnw.cmd clean
mvnw.cmd install -DskipTests
```

## Project Structure

```
cricket/
├── src/
│   ├── main/
│   │   ├── java/com/mahotsav/cricket/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── entity/          # JPA Entities
│   │   │   ├── repository/      # Data Access Layer
│   │   │   ├── service/         # Business Logic
│   │   │   ├── exception/       # Error Handling
│   │   │   └── MahotsavCricketManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── QUICKSTART.md
```

## Next Steps

1. ✅ Test all CRUD operations
2. ✅ Create multiple teams and players
3. ✅ Organize teams into pools
4. ✅ Track promoted teams
5. 🚀 Build a frontend UI (optional)

## Support

For issues or questions:
- Check the main README.md
- Review API documentation
- Check application logs in console

Happy Coding! 🏏
