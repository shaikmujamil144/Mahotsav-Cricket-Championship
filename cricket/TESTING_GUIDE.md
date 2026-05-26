# API Testing Guide

## ✅ Application Status

Your Spring Boot application is **RUNNING SUCCESSFULLY** on **http://localhost:8081**

- ✅ Server is running on port 8081
- ✅ Database tables created successfully (`teams` and `players`)
- ✅ All endpoints are accessible
- ✅ MySQL connection established

## 🧪 Testing Methods

### Method 1: Using Postman (RECOMMENDED)

1. **Import the Collection**
   - Open Postman
   - Click "Import"
   - Select `Mahotsav_Cricket_API.postman_collection.json`
   - All endpoints will be ready to test

2. **Test the Endpoints**
   - Start with "Create Team"
   - Then "Add Player to Team"
   - Test all other endpoints in sequence

### Method 2: Using Browser (GET requests only)

Open these URLs in your browser:

```
http://localhost:8081/api/teams
http://localhost:8081/api/players
http://localhost:8081/api/teams/institute/VFSTR
http://localhost:8081/api/teams/pool/1
http://localhost:8081/api/teams/promoted
```

### Method 3: Using PowerShell (Manual Commands)

#### Create a Team
```powershell
$headers = @{"Content-Type"="application/json"}
$body = @{
    teamName = "VFSTR Warriors"
    instituteName = "VFSTR"
    captain = "John Doe"
    viceCaptain = "Jane Smith"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8081/api/teams" -Method POST -Headers $headers -Body $body
```

#### Get All Teams
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
```

#### Add a Player
```powershell
$headers = @{"Content-Type"="application/json"}
$body = @{
    name = "Rajesh Kumar"
    registrationNumber = "21BCE1001"
    year = 2
    branch = "CSE"
    section = "A"
    mobileNumber = "9876543210"
} | ConvertTo-Json

Invoke-WebRequest -Uri "http://localhost:8081/api/players/team/1" -Method POST -Headers $headers -Body $body
```

### Method 4: Using cURL (if installed)

#### Create a Team
```bash
curl -X POST http://localhost:8081/api/teams \
  -H "Content-Type: application/json" \
  -d "{\"teamName\":\"VFSTR Warriors\",\"instituteName\":\"VFSTR\",\"captain\":\"John Doe\",\"viceCaptain\":\"Jane Smith\"}"
```

#### Get All Teams
```bash
curl http://localhost:8081/api/teams
```

## 📋 Complete API Reference

### Team Endpoints

| Method | URL | Description | Request Body |
|--------|-----|-------------|--------------|
| POST | `/api/teams` | Create team | `{"teamName":"...", "instituteName":"...", "captain":"...", "viceCaptain":"..."}` |
| GET | `/api/teams` | Get all teams | None |
| GET | `/api/teams/{id}` | Get team by ID | None |
| GET | `/api/teams/institute/{name}` | Get teams by institute | None |
| PUT | `/api/teams/{id}` | Update team | `{"teamName":"...", "instituteName":"...", "captain":"...", "viceCaptain":"..."}` |
| DELETE | `/api/teams/{id}` | Delete team | None |
| PUT | `/api/teams/{id}/pool` | Assign to pool | `{"poolNumber":1}` |
| GET | `/api/teams/pool/{number}` | Get teams by pool | None |
| PUT | `/api/teams/{id}/promote` | Promote team | None |
| GET | `/api/teams/promoted` | Get promoted teams | None |

### Player Endpoints

| Method | URL | Description | Request Body |
|--------|-----|-------------|--------------|
| POST | `/api/players/team/{teamId}` | Add player | `{"name":"...", "registrationNumber":"...", "year":2, "branch":"...", "section":"...", "mobileNumber":"..."}` |
| GET | `/api/players` | Get all players | None |
| GET | `/api/players/{id}` | Get player by ID | None |
| GET | `/api/players/team/{teamId}` | Get players by team | None |
| PUT | `/api/players/{id}` | Update player | `{"name":"...", "year":2, "branch":"...", "section":"...", "mobileNumber":"..."}` |
| DELETE | `/api/players/{id}` | Delete player | None |

## 🎯 Sample Test Workflow

### Step 1: Create Teams
```json
POST http://localhost:8081/api/teams
{
  "teamName": "VFSTR Warriors",
  "instituteName": "VFSTR",
  "captain": "John Doe",
  "viceCaptain": "Jane Smith"
}
```

### Step 2: Verify Team Creation
```
GET http://localhost:8081/api/teams
```

### Step 3: Add Players (13-15 per team)
```json
POST http://localhost:8081/api/players/team/1
{
  "name": "Rajesh Kumar",
  "registrationNumber": "21BCE1001",
  "year": 2,
  "branch": "CSE",
  "section": "A",
  "mobileNumber": "9876543210"
}
```

### Step 4: View Players
```
GET http://localhost:8081/api/players/team/1
```

### Step 5: Assign to Pool
```json
PUT http://localhost:8081/api/teams/1/pool
{
  "poolNumber": 1
}
```

### Step 6: View Pool Teams
```
GET http://localhost:8081/api/teams/pool/1
```

### Step 7: Promote Team
```
PUT http://localhost:8081/api/teams/1/promote
```

### Step 8: View Promoted Teams
```
GET http://localhost:8081/api/teams/promoted
```

## ✅ Validation Rules

1. **Team Name**: Required, must be unique
2. **Institute Name**: Required (VFSTR, VLITS, or VPC)
3. **Captain**: Required
4. **Vice Captain**: Required
5. **Player Registration Number**: Required, must be unique
6. **Mobile Number**: Required, must be 10 digits
7. **Team Size**: Must have 13-15 players
8. **Player Uniqueness**: Each player can belong to only one team

## 🔍 Troubleshooting

### If you get 400 Bad Request:
- Check JSON format is correct
- Ensure all required fields are provided
- Verify no duplicate team names or registration numbers

### If you get 404 Not Found:
- Check the team/player ID exists
- Verify the URL is correct

### If application is not responding:
- Check if it's still running: `netstat -ano | findstr :8081`
- Restart if needed: `mvnw.cmd spring-boot:run`

## 📊 Database Verification

You can also verify data directly in MySQL:

```sql
USE cricket_management;

-- View all teams
SELECT * FROM teams;

-- View all players
SELECT * FROM players;

-- View teams with player count
SELECT t.team_name, COUNT(p.id) as player_count 
FROM teams t 
LEFT JOIN players p ON t.id = p.team_id 
GROUP BY t.id, t.team_name;
```

## 🎉 Success Indicators

- ✅ GET `/api/teams` returns `[]` (empty array) initially
- ✅ POST creates team and returns team object with ID
- ✅ GET `/api/teams` returns array with created teams
- ✅ All CRUD operations work without errors

---

**Your application is fully functional and ready for testing!** 🏏
