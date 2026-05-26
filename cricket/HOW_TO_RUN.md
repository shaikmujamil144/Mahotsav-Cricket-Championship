# How to Run and Test the Application

## 🚀 Your Application is Already Running!

Your Spring Boot application is **currently running** on **http://localhost:8081**

## 📋 Step-by-Step Testing Guide

### Method 1: Using Postman (EASIEST & RECOMMENDED)

#### Step 1: Install Postman (if not installed)
- Download from: https://www.postman.com/downloads/
- Install and open Postman

#### Step 2: Import the API Collection
1. Open Postman
2. Click **"Import"** button (top left)
3. Click **"Upload Files"**
4. Navigate to: `c:\Users\Dell\Desktop\AJP\cricket\cricket\`
5. Select: `Mahotsav_Cricket_API.postman_collection.json`
6. Click **"Import"**

#### Step 3: Test the APIs
You'll see a collection called **"Mahotsav Cricket Management API"** with two folders:

**📁 Teams Folder:**
1. **Create Team** - Click and press "Send" to create a team
2. **Get All Teams** - View all created teams
3. **Get Team by ID** - Get specific team details
4. **Get Teams by Institute** - Filter by VFSTR/VLITS/VPC
5. **Update Team** - Modify team details
6. **Assign Team to Pool** - Assign to pool (1-8)
7. **Get Teams by Pool** - View teams in a pool
8. **Promote Team** - Mark team as promoted
9. **Get Promoted Teams** - View all promoted teams
10. **Delete Team** - Remove a team

**📁 Players Folder:**
1. **Add Player to Team** - Add player to team ID 1
2. **Get All Players** - View all players
3. **Get Player by ID** - Get specific player
4. **Get Players by Team** - View team's players
5. **Update Player** - Modify player details
6. **Delete Player** - Remove a player

#### Step 4: Test Workflow Example
```
1. Click "Create Team" → Send (creates Team ID: 1)
2. Click "Get All Teams" → Send (verify team created)
3. Click "Add Player to Team" → Send (adds player to Team 1)
4. Repeat step 3 for 12 more players (13-15 total)
5. Click "Get Players by Team" → Send (verify all players)
6. Click "Assign Team to Pool" → Send (assigns to Pool 1)
7. Click "Promote Team" → Send (marks as promoted)
8. Click "Get Promoted Teams" → Send (verify promotion)
```

---

### Method 2: Using Browser (For GET Requests Only)

Simply open these URLs in your browser:

1. **Get All Teams:**
   ```
   http://localhost:8081/api/teams
   ```

2. **Get All Players:**
   ```
   http://localhost:8081/api/players
   ```

3. **Get Teams by Institute (VFSTR):**
   ```
   http://localhost:8081/api/teams/institute/VFSTR
   ```

4. **Get Teams in Pool 1:**
   ```
   http://localhost:8081/api/teams/pool/1
   ```

5. **Get Promoted Teams:**
   ```
   http://localhost:8081/api/teams/promoted
   ```

---

### Method 3: Using PowerShell Commands

#### Create a Team:
```powershell
$headers = @{"Content-Type"="application/json"}
$body = @{
    teamName = "VFSTR Warriors"
    instituteName = "VFSTR"
    captain = "John Doe"
    viceCaptain = "Jane Smith"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -Headers $headers -Body $body
$response
```

#### Get All Teams:
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
```

#### Add a Player:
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

$response = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -Headers $headers -Body $body
$response
```

---

## 🔄 If Application is Not Running

### Start the Application:
```bash
cd c:\Users\Dell\Desktop\AJP\cricket\cricket
.\mvnw.cmd spring-boot:run
```

Wait for the message:
```
Started MahotsavCricketManagementApplication in X.XXX seconds
```

### Check if Running:
```powershell
netstat -ano | findstr :8081
```

You should see:
```
TCP    0.0.0.0:8081           0.0.0.0:0              LISTENING       [PID]
```

---

## 📊 Sample Test Data

### Create 3 Teams:

**Team 1:**
```json
{
  "teamName": "VFSTR Warriors",
  "instituteName": "VFSTR",
  "captain": "John Doe",
  "viceCaptain": "Jane Smith"
}
```

**Team 2:**
```json
{
  "teamName": "VLITS Champions",
  "instituteName": "VLITS",
  "captain": "Amit Singh",
  "viceCaptain": "Rahul Sharma"
}
```

**Team 3:**
```json
{
  "teamName": "VPC Tigers",
  "instituteName": "VPC",
  "captain": "Vijay Kumar",
  "viceCaptain": "Arun Reddy"
}
```

### Add Players (13 minimum per team):

**Player 1:**
```json
{
  "name": "Rajesh Kumar",
  "registrationNumber": "21BCE1001",
  "year": 2,
  "branch": "CSE",
  "section": "A",
  "mobileNumber": "9876543210"
}
```

**Player 2:**
```json
{
  "name": "Suresh Patel",
  "registrationNumber": "21BCE1002",
  "year": 2,
  "branch": "CSE",
  "section": "A",
  "mobileNumber": "9876543211"
}
```

*(Continue adding 11 more players with unique registration numbers)*

---

## ✅ Verification Checklist

- [ ] Application running on port 8081
- [ ] Can access http://localhost:8081/api/teams in browser
- [ ] Postman collection imported successfully
- [ ] Created at least 1 team
- [ ] Added 13-15 players to team
- [ ] Assigned team to pool
- [ ] Promoted team
- [ ] Verified all data in database

---

## 🎯 Quick Test (30 seconds)

1. Open browser
2. Go to: `http://localhost:8081/api/teams`
3. Should see: `[]` (empty array)
4. Open Postman
5. Import collection
6. Click "Create Team" → Send
7. Refresh browser - should see the team!

---

## 🆘 Troubleshooting

### Problem: Port 8081 already in use
**Solution:**
```powershell
# Find process using port 8081
netstat -ano | findstr :8081

# Kill the process (replace PID with actual number)
taskkill /PID [PID] /F

# Restart application
.\mvnw.cmd spring-boot:run
```

### Problem: Cannot connect to MySQL
**Solution:**
1. Check MySQL is running
2. Verify credentials in `application.properties`
3. Ensure database `cricket_management` exists

### Problem: 400 Bad Request
**Solution:**
- Check JSON format is correct
- Ensure all required fields are provided
- Verify no duplicate team names or registration numbers

---

## 🎉 Success!

Once you can:
- ✅ Create teams
- ✅ Add players
- ✅ View data
- ✅ Assign pools
- ✅ Promote teams

**Your application is fully functional!** 🏏

---

**Need Help?** Check:
- `README.md` - Full documentation
- `TESTING_GUIDE.md` - Detailed testing guide
- `PROJECT_SUMMARY.md` - Project overview
