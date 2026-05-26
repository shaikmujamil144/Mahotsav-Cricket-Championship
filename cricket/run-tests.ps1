Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "RUNNING COMPREHENSIVE API TESTS" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$baseUrl = "http://localhost:8081"
$testsPassed = 0
$testsFailed = 0

# Test 1: Create Team 1
Write-Host "TEST 1: Creating Team - VFSTR Warriors" -ForegroundColor Yellow
try {
    $headers = @{"Content-Type"="application/json"}
    $body = @{
        teamName = "VFSTR Warriors"
        instituteName = "VFSTR"
        captain = "John Doe"
        viceCaptain = "Jane Smith"
    } | ConvertTo-Json
    
    $team1 = Invoke-RestMethod -Uri "$baseUrl/api/teams" -Method POST -Headers $headers -Body $body
    Write-Host "  ✓ PASSED - Team ID: $($team1.id), Name: $($team1.teamName)" -ForegroundColor Green
    $testsPassed++
    $team1Id = $team1.id
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 2: Create Team 2
Write-Host "`nTEST 2: Creating Team - VLITS Champions" -ForegroundColor Yellow
try {
    $headers = @{"Content-Type"="application/json"}
    $body = @{
        teamName = "VLITS Champions"
        instituteName = "VLITS"
        captain = "Amit Singh"
        viceCaptain = "Rahul Sharma"
    } | ConvertTo-Json
    
    $team2 = Invoke-RestMethod -Uri "$baseUrl/api/teams" -Method POST -Headers $headers -Body $body
    Write-Host "  ✓ PASSED - Team ID: $($team2.id), Name: $($team2.teamName)" -ForegroundColor Green
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 3: Create Team 3
Write-Host "`nTEST 3: Creating Team - VPC Tigers" -ForegroundColor Yellow
try {
    $headers = @{"Content-Type"="application/json"}
    $body = @{
        teamName = "VPC Tigers"
        instituteName = "VPC"
        captain = "Vijay Kumar"
        viceCaptain = "Arun Reddy"
    } | ConvertTo-Json
    
    $team3 = Invoke-RestMethod -Uri "$baseUrl/api/teams" -Method POST -Headers $headers -Body $body
    Write-Host "  ✓ PASSED - Team ID: $($team3.id), Name: $($team3.teamName)" -ForegroundColor Green
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 4: Get All Teams
Write-Host "`nTEST 4: Getting All Teams" -ForegroundColor Yellow
try {
    $allTeams = Invoke-RestMethod -Uri "$baseUrl/api/teams" -Method GET
    Write-Host "  ✓ PASSED - Total Teams: $($allTeams.Count)" -ForegroundColor Green
    foreach ($team in $allTeams) {
        Write-Host "    - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
    }
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 5: Add Players to Team 1
Write-Host "`nTEST 5: Adding 13 Players to VFSTR Warriors" -ForegroundColor Yellow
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

$playersAdded = 0
foreach ($player in $players) {
    try {
        $headers = @{"Content-Type"="application/json"}
        $body = $player | ConvertTo-Json
        Invoke-RestMethod -Uri "$baseUrl/api/players/team/1" -Method POST -Headers $headers -Body $body | Out-Null
        $playersAdded++
        Write-Host "  ✓ Added: $($player.name)" -ForegroundColor Green
    } catch {
        Write-Host "  ✗ Failed: $($player.name)" -ForegroundColor Red
    }
}
if ($playersAdded -eq 13) {
    Write-Host "  ✓ PASSED - All 13 players added" -ForegroundColor Green
    $testsPassed++
} else {
    Write-Host "  ✗ FAILED - Only $playersAdded players added" -ForegroundColor Red
    $testsFailed++
}

# Test 6: Get Players by Team
Write-Host "`nTEST 6: Getting Players for Team 1" -ForegroundColor Yellow
try {
    $teamPlayers = Invoke-RestMethod -Uri "$baseUrl/api/players/team/1" -Method GET
    Write-Host "  ✓ PASSED - Total Players: $($teamPlayers.Count)" -ForegroundColor Green
    foreach ($player in $teamPlayers) {
        Write-Host "    - $($player.name) ($($player.registrationNumber))" -ForegroundColor Gray
    }
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 7: Get Teams by Institute
Write-Host "`nTEST 7: Getting Teams from VFSTR Institute" -ForegroundColor Yellow
try {
    $vfstrTeams = Invoke-RestMethod -Uri "$baseUrl/api/teams/institute/VFSTR" -Method GET
    Write-Host "  ✓ PASSED - VFSTR Teams: $($vfstrTeams.Count)" -ForegroundColor Green
    foreach ($team in $vfstrTeams) {
        Write-Host "    - $($team.teamName)" -ForegroundColor Gray
    }
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 8: Assign Teams to Pools
Write-Host "`nTEST 8: Assigning Teams to Pools" -ForegroundColor Yellow
try {
    $headers = @{"Content-Type"="application/json"}
    
    $body1 = @{poolNumber=1} | ConvertTo-Json
    Invoke-RestMethod -Uri "$baseUrl/api/teams/1/pool" -Method PUT -Headers $headers -Body $body1 | Out-Null
    Write-Host "  ✓ Team 1 assigned to Pool 1" -ForegroundColor Green
    
    $body2 = @{poolNumber=1} | ConvertTo-Json
    Invoke-RestMethod -Uri "$baseUrl/api/teams/2/pool" -Method PUT -Headers $headers -Body $body2 | Out-Null
    Write-Host "  ✓ Team 2 assigned to Pool 1" -ForegroundColor Green
    
    $body3 = @{poolNumber=2} | ConvertTo-Json
    Invoke-RestMethod -Uri "$baseUrl/api/teams/3/pool" -Method PUT -Headers $headers -Body $body3 | Out-Null
    Write-Host "  ✓ Team 3 assigned to Pool 2" -ForegroundColor Green
    
    Write-Host "  ✓ PASSED - All teams assigned to pools" -ForegroundColor Green
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 9: Get Teams by Pool
Write-Host "`nTEST 9: Getting Teams in Pool 1" -ForegroundColor Yellow
try {
    $pool1Teams = Invoke-RestMethod -Uri "$baseUrl/api/teams/pool/1" -Method GET
    Write-Host "  ✓ PASSED - Pool 1 Teams: $($pool1Teams.Count)" -ForegroundColor Green
    foreach ($team in $pool1Teams) {
        Write-Host "    - $($team.teamName)" -ForegroundColor Gray
    }
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 10: Promote Team
Write-Host "`nTEST 10: Promoting Team 1 to Main Championship" -ForegroundColor Yellow
try {
    $promoted = Invoke-RestMethod -Uri "$baseUrl/api/teams/1/promote" -Method PUT
    Write-Host "  ✓ PASSED - Team promoted: $($promoted.teamName)" -ForegroundColor Green
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 11: Get Promoted Teams
Write-Host "`nTEST 11: Getting All Promoted Teams" -ForegroundColor Yellow
try {
    $promotedTeams = Invoke-RestMethod -Uri "$baseUrl/api/teams/promoted" -Method GET
    Write-Host "  ✓ PASSED - Promoted Teams: $($promotedTeams.Count)" -ForegroundColor Green
    foreach ($team in $promotedTeams) {
        Write-Host "    - $($team.teamName) (Promoted: $($team.promoted))" -ForegroundColor Gray
    }
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Test 12: Get Team by ID
Write-Host "`nTEST 12: Getting Team by ID (Team 1)" -ForegroundColor Yellow
try {
    $team = Invoke-RestMethod -Uri "$baseUrl/api/teams/1" -Method GET
    Write-Host "  ✓ PASSED - Team: $($team.teamName)" -ForegroundColor Green
    Write-Host "    Institute: $($team.instituteName)" -ForegroundColor Gray
    Write-Host "    Captain: $($team.captain)" -ForegroundColor Gray
    Write-Host "    Pool: $($team.poolNumber)" -ForegroundColor Gray
    Write-Host "    Promoted: $($team.promoted)" -ForegroundColor Gray
    $testsPassed++
} catch {
    Write-Host "  ✗ FAILED - $($_.Exception.Message)" -ForegroundColor Red
    $testsFailed++
}

# Final Summary
Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "TEST RESULTS SUMMARY" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Total Tests: $($testsPassed + $testsFailed)" -ForegroundColor White
Write-Host "Passed: $testsPassed" -ForegroundColor Green
Write-Host "Failed: $testsFailed" -ForegroundColor Red

if ($testsFailed -eq 0) {
    Write-Host "`n🎉 ALL TESTS PASSED! APPLICATION IS FULLY FUNCTIONAL! 🎉" -ForegroundColor Green
} else {
    Write-Host "`n⚠️  Some tests failed. Check the output above." -ForegroundColor Yellow
}
Write-Host "========================================`n" -ForegroundColor Cyan
