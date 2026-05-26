# Final API Test Script with Error Handling

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Mahotsav Cricket Management API Tests" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

# Test 1: Create Team
Write-Host "TEST 1: Creating Team - VFSTR Warriors" -ForegroundColor Yellow
try {
    $team1Body = '{"teamName":"VFSTR Warriors","instituteName":"VFSTR","captain":"John Doe","viceCaptain":"Jane Smith"}'
    $team1 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team1Body
    Write-Host "SUCCESS: Team created with ID: $($team1.id)" -ForegroundColor Green
    Write-Host "  Name: $($team1.teamName)" -ForegroundColor Gray
    Write-Host "  Institute: $($team1.instituteName)" -ForegroundColor Gray
    Write-Host "  Captain: $($team1.captain)" -ForegroundColor Gray
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 2: Create Another Team
Write-Host "TEST 2: Creating Team - VLITS Champions" -ForegroundColor Yellow
try {
    $team2Body = '{"teamName":"VLITS Champions","instituteName":"VLITS","captain":"Amit Singh","viceCaptain":"Rahul Sharma"}'
    $team2 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team2Body
    Write-Host "SUCCESS: Team created with ID: $($team2.id)" -ForegroundColor Green
    Write-Host "  Name: $($team2.teamName)" -ForegroundColor Gray
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 3: Get All Teams
Write-Host "TEST 3: Getting All Teams" -ForegroundColor Yellow
try {
    $allTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
    Write-Host "SUCCESS: Retrieved $($allTeams.Count) teams" -ForegroundColor Green
    foreach ($team in $allTeams) {
        Write-Host "  - ID: $($team.id), Name: $($team.teamName), Institute: $($team.instituteName)" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 4: Add Player to Team
Write-Host "TEST 4: Adding Player to Team 1" -ForegroundColor Yellow
try {
    $player1Body = '{"name":"Rajesh Kumar","registrationNumber":"21BCE1001","year":2,"branch":"CSE","section":"A","mobileNumber":"9876543210"}'
    $player1 = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player1Body
    Write-Host "SUCCESS: Player added with ID: $($player1.id)" -ForegroundColor Green
    Write-Host "  Name: $($player1.name)" -ForegroundColor Gray
    Write-Host "  Registration: $($player1.registrationNumber)" -ForegroundColor Gray
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 5: Add More Players
Write-Host "TEST 5: Adding 12 More Players to Team 1" -ForegroundColor Yellow
$playerNames = @("Suresh Patel", "Ramesh Babu", "Krishna Murthy", "Venkat Rao", "Sai Kumar", 
                 "Prakash Reddy", "Naveen Kumar", "Mahesh Babu", "Ravi Teja", 
                 "Charan Kumar", "Harish Rao", "Srikanth Reddy")
$regStart = 1002
$phoneStart = 9876543211

$successCount = 0
for ($i = 0; $i -lt $playerNames.Count; $i++) {
    try {
        $regNum = "21BCE$regStart"
        $phone = "$phoneStart"
        $playerBody = "{`"name`":`"$($playerNames[$i])`",`"registrationNumber`":`"$regNum`",`"year`":2,`"branch`":`"CSE`",`"section`":`"A`",`"mobileNumber`":`"$phone`"}"
        Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $playerBody | Out-Null
        $successCount++
        Write-Host "  Added: $($playerNames[$i])" -ForegroundColor Green
        $regStart++
        $phoneStart++
    } catch {
        Write-Host "  Failed: $($playerNames[$i])" -ForegroundColor Red
    }
}
Write-Host "SUCCESS: Added $successCount players" -ForegroundColor Green

Write-Host "`n----------------------------------------`n"

# Test 6: Get Players by Team
Write-Host "TEST 6: Getting Players for Team 1" -ForegroundColor Yellow
try {
    $teamPlayers = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method GET
    Write-Host "SUCCESS: Retrieved $($teamPlayers.Count) players" -ForegroundColor Green
    foreach ($player in $teamPlayers) {
        Write-Host "  - $($player.name) ($($player.registrationNumber))" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 7: Get Teams by Institute
Write-Host "TEST 7: Getting Teams from VFSTR Institute" -ForegroundColor Yellow
try {
    $vfstrTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/institute/VFSTR" -Method GET
    Write-Host "SUCCESS: Retrieved $($vfstrTeams.Count) VFSTR teams" -ForegroundColor Green
    foreach ($team in $vfstrTeams) {
        Write-Host "  - $($team.teamName)" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 8: Assign Team to Pool
Write-Host "TEST 8: Assigning Team 1 to Pool 1" -ForegroundColor Yellow
try {
    $poolBody = '{"poolNumber":1}'
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/pool" -Method PUT -ContentType "application/json" -Body $poolBody
    Write-Host "SUCCESS: Team assigned to Pool $($result.poolNumber)" -ForegroundColor Green
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 9: Get Teams by Pool
Write-Host "TEST 9: Getting Teams in Pool 1" -ForegroundColor Yellow
try {
    $pool1Teams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/pool/1" -Method GET
    Write-Host "SUCCESS: Retrieved $($pool1Teams.Count) teams in Pool 1" -ForegroundColor Green
    foreach ($team in $pool1Teams) {
        Write-Host "  - $($team.teamName)" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 10: Promote Team
Write-Host "TEST 10: Promoting Team 1 to Main Championship" -ForegroundColor Yellow
try {
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/promote" -Method PUT
    Write-Host "SUCCESS: Team promoted!" -ForegroundColor Green
    Write-Host "  Promoted Status: $($result.promoted)" -ForegroundColor Gray
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n----------------------------------------`n"

# Test 11: Get Promoted Teams
Write-Host "TEST 11: Getting All Promoted Teams" -ForegroundColor Yellow
try {
    $promotedTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/promoted" -Method GET
    Write-Host "SUCCESS: Retrieved $($promotedTeams.Count) promoted teams" -ForegroundColor Green
    foreach ($team in $promotedTeams) {
        Write-Host "  - $($team.teamName) (Promoted: $($team.promoted))" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "API Testing Complete!" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan
