# Test API Script for Mahotsav Cricket Management System

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Testing Mahotsav Cricket Management API" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Test 1: Create Team 1 - VFSTR Warriors
Write-Host "1. Creating Team: VFSTR Warriors" -ForegroundColor Yellow
$team1 = @{
    teamName = "VFSTR Warriors"
    instituteName = "VFSTR"
    captain = "John Doe"
    viceCaptain = "Jane Smith"
} | ConvertTo-Json

try {
    $result1 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team1
    Write-Host "✓ Team created successfully!" -ForegroundColor Green
    Write-Host "  Team ID: $($result1.id)" -ForegroundColor Gray
    Write-Host "  Team Name: $($result1.teamName)" -ForegroundColor Gray
    $team1Id = $result1.id
} catch {
    Write-Host "✗ Failed to create team" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}
Write-Host ""

# Test 2: Create Team 2 - VLITS Champions
Write-Host "2. Creating Team: VLITS Champions" -ForegroundColor Yellow
$team2 = @{
    teamName = "VLITS Champions"
    instituteName = "VLITS"
    captain = "Amit Singh"
    viceCaptain = "Rahul Sharma"
} | ConvertTo-Json

try {
    $result2 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team2
    Write-Host "✓ Team created successfully!" -ForegroundColor Green
    Write-Host "  Team ID: $($result2.id)" -ForegroundColor Gray
    Write-Host "  Team Name: $($result2.teamName)" -ForegroundColor Gray
    $team2Id = $result2.id
} catch {
    Write-Host "✗ Failed to create team" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}
Write-Host ""

# Test 3: Create Team 3 - VPC Tigers
Write-Host "3. Creating Team: VPC Tigers" -ForegroundColor Yellow
$team3 = @{
    teamName = "VPC Tigers"
    instituteName = "VPC"
    captain = "Vijay Kumar"
    viceCaptain = "Arun Reddy"
} | ConvertTo-Json

try {
    $result3 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team3
    Write-Host "✓ Team created successfully!" -ForegroundColor Green
    Write-Host "  Team ID: $($result3.id)" -ForegroundColor Gray
    Write-Host "  Team Name: $($result3.teamName)" -ForegroundColor Gray
    $team3Id = $result3.id
} catch {
    Write-Host "✗ Failed to create team" -ForegroundColor Red
    Write-Host $_.Exception.Message -ForegroundColor Red
}
Write-Host ""

# Test 4: Get All Teams
Write-Host "4. Getting All Teams" -ForegroundColor Yellow
try {
    $allTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
    Write-Host "✓ Retrieved $($allTeams.Count) teams" -ForegroundColor Green
    foreach ($team in $allTeams) {
        Write-Host "  - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Failed to get teams" -ForegroundColor Red
}
Write-Host ""

# Test 5: Add Players to VFSTR Warriors
Write-Host "5. Adding 13 Players to VFSTR Warriors" -ForegroundColor Yellow
$players = @(
    @{name="Rajesh Kumar"; registrationNumber="21BCE1001"; year=2; branch="CSE"; section="A"; mobileNumber="9876543210"},
    @{name="Suresh Patel"; registrationNumber="21BCE1002"; year=2; branch="CSE"; section="A"; mobileNumber="9876543211"},
    @{name="Ramesh Babu"; registrationNumber="21BCE1003"; year=3; branch="CSE"; section="B"; mobileNumber="9876543212"},
    @{name="Krishna Murthy"; registrationNumber="21BCE1004"; year=2; branch="IT"; section="A"; mobileNumber="9876543213"},
    @{name="Venkat Rao"; registrationNumber="21BCE1005"; year=2; branch="ECE"; section="A"; mobileNumber="9876543214"},
    @{name="Sai Kumar"; registrationNumber="21BCE1006"; year=3; branch="CSE"; section="A"; mobileNumber="9876543215"},
    @{name="Prakash Reddy"; registrationNumber="21BCE1007"; year=2; branch="MECH"; section="B"; mobileNumber="9876543216"},
    @{name="Naveen Kumar"; registrationNumber="21BCE1008"; year=2; branch="CSE"; section="C"; mobileNumber="9876543217"},
    @{name="Mahesh Babu"; registrationNumber="21BCE1009"; year=3; branch="IT"; section="A"; mobileNumber="9876543218"},
    @{name="Ravi Teja"; registrationNumber="21BCE1010"; year=2; branch="ECE"; section="B"; mobileNumber="9876543219"},
    @{name="Charan Kumar"; registrationNumber="21BCE1011"; year=2; branch="CSE"; section="A"; mobileNumber="9876543220"},
    @{name="Harish Rao"; registrationNumber="21BCE1012"; year=3; branch="MECH"; section="A"; mobileNumber="9876543221"},
    @{name="Srikanth Reddy"; registrationNumber="21BCE1013"; year=2; branch="IT"; section="B"; mobileNumber="9876543222"}
)

$playerCount = 0
foreach ($player in $players) {
    $playerJson = $player | ConvertTo-Json
    try {
        $result = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $playerJson
        $playerCount++
        Write-Host "  ✓ Added: $($player.name)" -ForegroundColor Green
    } catch {
        Write-Host "  ✗ Failed to add: $($player.name)" -ForegroundColor Red
    }
}
Write-Host "✓ Added $playerCount players to VFSTR Warriors" -ForegroundColor Green
Write-Host ""

# Test 6: Get Players by Team
Write-Host "6. Getting Players for VFSTR Warriors" -ForegroundColor Yellow
try {
    $teamPlayers = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method GET
    Write-Host "✓ Retrieved $($teamPlayers.Count) players" -ForegroundColor Green
    foreach ($player in $teamPlayers) {
        Write-Host "  - $($player.name) ($($player.registrationNumber))" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Failed to get players" -ForegroundColor Red
}
Write-Host ""

# Test 7: Get Teams by Institute
Write-Host "7. Getting Teams from VFSTR Institute" -ForegroundColor Yellow
try {
    $vfstrTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/institute/VFSTR" -Method GET
    Write-Host "✓ Retrieved $($vfstrTeams.Count) VFSTR teams" -ForegroundColor Green
    foreach ($team in $vfstrTeams) {
        Write-Host "  - $($team.teamName)" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Failed to get teams by institute" -ForegroundColor Red
}
Write-Host ""

# Test 8: Assign Team to Pool
Write-Host "8. Assigning VFSTR Warriors to Pool 1" -ForegroundColor Yellow
$poolData = @{poolNumber = 1} | ConvertTo-Json
try {
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/pool" -Method PUT -ContentType "application/json" -Body $poolData
    Write-Host "✓ Team assigned to Pool $($result.poolNumber)" -ForegroundColor Green
} catch {
    Write-Host "✗ Failed to assign pool" -ForegroundColor Red
}
Write-Host ""

# Test 9: Assign More Teams to Pools
Write-Host "9. Assigning Other Teams to Pools" -ForegroundColor Yellow
$poolData2 = @{poolNumber = 1} | ConvertTo-Json
try {
    Invoke-RestMethod -Uri "http://localhost:8081/api/teams/2/pool" -Method PUT -ContentType "application/json" -Body $poolData2 | Out-Null
    Write-Host "  ✓ VLITS Champions assigned to Pool 1" -ForegroundColor Green
} catch {
    Write-Host "  ✗ Failed" -ForegroundColor Red
}

$poolData3 = @{poolNumber = 2} | ConvertTo-Json
try {
    Invoke-RestMethod -Uri "http://localhost:8081/api/teams/3/pool" -Method PUT -ContentType "application/json" -Body $poolData3 | Out-Null
    Write-Host "  ✓ VPC Tigers assigned to Pool 2" -ForegroundColor Green
} catch {
    Write-Host "  ✗ Failed" -ForegroundColor Red
}
Write-Host ""

# Test 10: Get Teams by Pool
Write-Host "10. Getting Teams in Pool 1" -ForegroundColor Yellow
try {
    $pool1Teams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/pool/1" -Method GET
    Write-Host "✓ Retrieved $($pool1Teams.Count) teams in Pool 1" -ForegroundColor Green
    foreach ($team in $pool1Teams) {
        Write-Host "  - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Failed to get pool teams" -ForegroundColor Red
}
Write-Host ""

# Test 11: Promote Team
Write-Host "11. Promoting VFSTR Warriors to Main Championship" -ForegroundColor Yellow
try {
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/promote" -Method PUT
    Write-Host "✓ Team promoted successfully!" -ForegroundColor Green
} catch {
    Write-Host "✗ Failed to promote team" -ForegroundColor Red
}
Write-Host ""

# Test 12: Get Promoted Teams
Write-Host "12. Getting All Promoted Teams" -ForegroundColor Yellow
try {
    $promotedTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/promoted" -Method GET
    Write-Host "✓ Retrieved $($promotedTeams.Count) promoted teams" -ForegroundColor Green
    foreach ($team in $promotedTeams) {
        Write-Host "  - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
    }
} catch {
    Write-Host "✗ Failed to get promoted teams" -ForegroundColor Red
}
Write-Host ""

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "API Testing Complete!" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
