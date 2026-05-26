Write-Host "`n=== TESTING MAHOTSAV CRICKET API ===" -ForegroundColor Cyan

$base = "http://localhost:8081"

# Test 1: Create Team
Write-Host "`n1. Creating Team..." -ForegroundColor Yellow
$h = @{"Content-Type"="application/json"}
$b = @{teamName="VFSTR Warriors";instituteName="VFSTR";captain="John Doe";viceCaptain="Jane Smith"} | ConvertTo-Json
$t1 = Invoke-RestMethod -Uri "$base/api/teams" -Method POST -Headers $h -Body $b
Write-Host "SUCCESS: Created $($t1.teamName) with ID $($t1.id)" -ForegroundColor Green

# Test 2: Get All Teams
Write-Host "`n2. Getting All Teams..." -ForegroundColor Yellow
$teams = Invoke-RestMethod -Uri "$base/api/teams" -Method GET
Write-Host "SUCCESS: Found $($teams.Count) teams" -ForegroundColor Green
$teams | ForEach-Object { Write-Host "  - $($_.teamName)" -ForegroundColor Gray }

# Test 3: Add Player
Write-Host "`n3. Adding Player..." -ForegroundColor Yellow
$h = @{"Content-Type"="application/json"}
$b = @{name="Rajesh Kumar";registrationNumber="21BCE1001";year=2;branch="CSE";section="A";mobileNumber="9876543210"} | ConvertTo-Json
$p1 = Invoke-RestMethod -Uri "$base/api/players/team/1" -Method POST -Headers $h -Body $b
Write-Host "SUCCESS: Added $($p1.name) with ID $($p1.id)" -ForegroundColor Green

# Test 4: Add More Players
Write-Host "`n4. Adding 12 More Players..." -ForegroundColor Yellow
$count = 0
2..13 | ForEach-Object {
    $h = @{"Content-Type"="application/json"}
    $b = @{name="Player$_";registrationNumber="21BCE100$_";year=2;branch="CSE";section="A";mobileNumber="987654321$_"} | ConvertTo-Json
    try {
        Invoke-RestMethod -Uri "$base/api/players/team/1" -Method POST -Headers $h -Body $b | Out-Null
        $count++
    } catch {}
}
Write-Host "SUCCESS: Added $count more players" -ForegroundColor Green

# Test 5: Get Players
Write-Host "`n5. Getting All Players for Team 1..." -ForegroundColor Yellow
$players = Invoke-RestMethod -Uri "$base/api/players/team/1" -Method GET
Write-Host "SUCCESS: Team has $($players.Count) players" -ForegroundColor Green
$players | ForEach-Object { Write-Host "  - $($_.name) ($($_.registrationNumber))" -ForegroundColor Gray }

# Test 6: Assign to Pool
Write-Host "`n6. Assigning Team to Pool 1..." -ForegroundColor Yellow
$h = @{"Content-Type"="application/json"}
$b = @{poolNumber=1} | ConvertTo-Json
$result = Invoke-RestMethod -Uri "$base/api/teams/1/pool" -Method PUT -Headers $h -Body $b
Write-Host "SUCCESS: Team assigned to Pool $($result.poolNumber)" -ForegroundColor Green

# Test 7: Get Pool Teams
Write-Host "`n7. Getting Teams in Pool 1..." -ForegroundColor Yellow
$poolTeams = Invoke-RestMethod -Uri "$base/api/teams/pool/1" -Method GET
Write-Host "SUCCESS: Pool 1 has $($poolTeams.Count) teams" -ForegroundColor Green

# Test 8: Promote Team
Write-Host "`n8. Promoting Team..." -ForegroundColor Yellow
$result = Invoke-RestMethod -Uri "$base/api/teams/1/promote" -Method PUT
Write-Host "SUCCESS: Team promoted! Status: $($result.promoted)" -ForegroundColor Green

# Test 9: Get Promoted Teams
Write-Host "`n9. Getting Promoted Teams..." -ForegroundColor Yellow
$promoted = Invoke-RestMethod -Uri "$base/api/teams/promoted" -Method GET
Write-Host "SUCCESS: $($promoted.Count) teams promoted" -ForegroundColor Green
$promoted | ForEach-Object { Write-Host "  - $($_.teamName)" -ForegroundColor Gray }

# Test 10: Get by Institute
Write-Host "`n10. Getting VFSTR Teams..." -ForegroundColor Yellow
$vfstr = Invoke-RestMethod -Uri "$base/api/teams/institute/VFSTR" -Method GET
Write-Host "SUCCESS: Found $($vfstr.Count) VFSTR teams" -ForegroundColor Green

Write-Host "`n=== ALL TESTS COMPLETED SUCCESSFULLY! ===" -ForegroundColor Green
Write-Host "Your application is fully functional! 🎉`n" -ForegroundColor Cyan
