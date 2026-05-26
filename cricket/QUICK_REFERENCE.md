# Quick Reference Card

## 🚀 Application Info
- **URL:** http://localhost:8081
- **Status:** ✅ RUNNING
- **Database:** MySQL (cricket_management)

## 📍 Quick Access URLs

```
Teams:    http://localhost:8081/api/teams
Players:  http://localhost:8081/api/players
VFSTR:    http://localhost:8081/api/teams/institute/VFSTR
Pool 1:   http://localhost:8081/api/teams/pool/1
Promoted: http://localhost:8081/api/teams/promoted
```

## 🎯 Postman Setup (3 Steps)

1. **Download Postman:** https://www.postman.com/downloads/
2. **Import Collection:** 
   - Click "Import" → Upload Files
   - Select: `Mahotsav_Cricket_API.postman_collection.json`
3. **Test:** Click any request → Press "Send"

## 📝 Sample Requests

### Create Team (POST)
```
URL: http://localhost:8081/api/teams
Method: POST
Body (JSON):
{
  "teamName": "VFSTR Warriors",
  "instituteName": "VFSTR",
  "captain": "John Doe",
  "viceCaptain": "Jane Smith"
}
```

### Add Player (POST)
```
URL: http://localhost:8081/api/players/team/1
Method: POST
Body (JSON):
{
  "name": "Rajesh Kumar",
  "registrationNumber": "21BCE1001",
  "year": 2,
  "branch": "CSE",
  "section": "A",
  "mobileNumber": "9876543210"
}
```

### Assign to Pool (PUT)
```
URL: http://localhost:8081/api/teams/1/pool
Method: PUT
Body (JSON):
{
  "poolNumber": 1
}
```

### Promote Team (PUT)
```
URL: http://localhost:8081/api/teams/1/promote
Method: PUT
Body: (empty)
```

## 🔧 Common Commands

### Start Application
```bash
cd c:\Users\Dell\Desktop\AJP\cricket\cricket
.\mvnw.cmd spring-boot:run
```

### Check if Running
```powershell
netstat -ano | findstr :8081
```

### Test in Browser
```
http://localhost:8081/api/teams
```

### Test in PowerShell
```powershell
Invoke-RestMethod -Uri http://localhost:8081/api/teams
```

## 📊 All Endpoints

### Teams (10 endpoints)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/teams` | Create team |
| GET | `/api/teams` | Get all teams |
| GET | `/api/teams/{id}` | Get team by ID |
| GET | `/api/teams/institute/{name}` | Get by institute |
| PUT | `/api/teams/{id}` | Update team |
| DELETE | `/api/teams/{id}` | Delete team |
| PUT | `/api/teams/{id}/pool` | Assign to pool |
| GET | `/api/teams/pool/{number}` | Get by pool |
| PUT | `/api/teams/{id}/promote` | Promote team |
| GET | `/api/teams/promoted` | Get promoted |

### Players (6 endpoints)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/players/team/{teamId}` | Add player |
| GET | `/api/players` | Get all players |
| GET | `/api/players/{id}` | Get player by ID |
| GET | `/api/players/team/{teamId}` | Get by team |
| PUT | `/api/players/{id}` | Update player |
| DELETE | `/api/players/{id}` | Delete player |

## ✅ Testing Workflow

```
1. Create Team          → POST /api/teams
2. Verify Creation      → GET /api/teams
3. Add 13 Players       → POST /api/players/team/1 (repeat 13x)
4. View Players         → GET /api/players/team/1
5. Assign to Pool       → PUT /api/teams/1/pool
6. View Pool Teams      → GET /api/teams/pool/1
7. Promote Team         → PUT /api/teams/1/promote
8. View Promoted        → GET /api/teams/promoted
```

## 🎓 Institutes
- VFSTR
- VLITS
- VPC

## 📏 Validation Rules
- Team name: Required, unique
- Players per team: 13-15
- Registration number: Unique
- Mobile: 10 digits
- One player = One team only

## 📁 Important Files
- `HOW_TO_RUN.md` - Detailed instructions
- `TESTING_GUIDE.md` - Complete testing guide
- `README.md` - Full documentation
- `Mahotsav_Cricket_API.postman_collection.json` - Postman collection

---

**🏏 Ready to Test!**
