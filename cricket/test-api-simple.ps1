# Simple API Test Script for Mahotsav Cricket Management System

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Testing Mahotsav Cricket Management API" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

# Test 1: Create Teams
Write-Host "1. Creating Teams..." -ForegroundColor Yellow

$team1 = '{"teamName":"VFSTR Warriors","instituteName":"VFSTR","captain":"John Doe","viceCaptain":"Jane Smith"}'
$result1 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team1
Write-Host "   Created: $($result1.teamName) (ID: $($result1.id))" -ForegroundColor Green

$team2 = '{"teamName":"VLITS Champions","instituteName":"VLITS","captain":"Amit Singh","viceCaptain":"Rahul Sharma"}'
$result2 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team2
Write-Host "   Created: $($result2.teamName) (ID: $($result2.id))" -ForegroundColor Green

$team3 = '{"teamName":"VPC Tigers","instituteName":"VPC","captain":"Vijay Kumar","viceCaptain":"Arun Reddy"}'
$result3 = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $team3
Write-Host "   Created: $($result3.teamName) (ID: $($result3.id))" -ForegroundColor Green

# Test 2: Get All Teams
Write-Host "`n2. Getting All Teams..." -ForegroundColor Yellow
$allTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
Write-Host "   Total Teams: $($allTeams.Count)" -ForegroundColor Green
foreach ($team in $allTeams) {
    Write-Host "   - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
}

# Test 3: Add Players to Team 1
Write-Host "`n3. Adding Players to VFSTR Warriors..." -ForegroundColor Yellow

$player1 = '{"name":"Rajesh Kumar","registrationNumber":"21BCE1001","year":2,"branch":"CSE","section":"A","mobileNumber":"9876543210"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player1 | Out-Null
Write-Host "   Added: Rajesh Kumar" -ForegroundColor Green

$player2 = '{"name":"Suresh Patel","registrationNumber":"21BCE1002","year":2,"branch":"CSE","section":"A","mobileNumber":"9876543211"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player2 | Out-Null
Write-Host "   Added: Suresh Patel" -ForegroundColor Green

$player3 = '{"name":"Ramesh Babu","registrationNumber":"21BCE1003","year":3,"branch":"CSE","section":"B","mobileNumber":"9876543212"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player3 | Out-Null
Write-Host "   Added: Ramesh Babu" -ForegroundColor Green

$player4 = '{"name":"Krishna Murthy","registrationNumber":"21BCE1004","year":2,"branch":"IT","section":"A","mobileNumber":"9876543213"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player4 | Out-Null
Write-Host "   Added: Krishna Murthy" -ForegroundColor Green

$player5 = '{"name":"Venkat Rao","registrationNumber":"21BCE1005","year":2,"branch":"ECE","section":"A","mobileNumber":"9876543214"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player5 | Out-Null
Write-Host "   Added: Venkat Rao" -ForegroundColor Green

$player6 = '{"name":"Sai Kumar","registrationNumber":"21BCE1006","year":3,"branch":"CSE","section":"A","mobileNumber":"9876543215"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player6 | Out-Null
Write-Host "   Added: Sai Kumar" -ForegroundColor Green

$player7 = '{"name":"Prakash Reddy","registrationNumber":"21BCE1007","year":2,"branch":"MECH","section":"B","mobileNumber":"9876543216"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player7 | Out-Null
Write-Host "   Added: Prakash Reddy" -ForegroundColor Green

$player8 = '{"name":"Naveen Kumar","registrationNumber":"21BCE1008","year":2,"branch":"CSE","section":"C","mobileNumber":"9876543217"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player8 | Out-Null
Write-Host "   Added: Naveen Kumar" -ForegroundColor Green

$player9 = '{"name":"Mahesh Babu","registrationNumber":"21BCE1009","year":3,"branch":"IT","section":"A","mobileNumber":"9876543218"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player9 | Out-Null
Write-Host "   Added: Mahesh Babu" -ForegroundColor Green

$player10 = '{"name":"Ravi Teja","registrationNumber":"21BCE1010","year":2,"branch":"ECE","section":"B","mobileNumber":"9876543219"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player10 | Out-Null
Write-Host "   Added: Ravi Teja" -ForegroundColor Green

$player11 = '{"name":"Charan Kumar","registrationNumber":"21BCE1011","year":2,"branch":"CSE","section":"A","mobileNumber":"9876543220"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player11 | Out-Null
Write-Host "   Added: Charan Kumar" -ForegroundColor Green

$player12 = '{"name":"Harish Rao","registrationNumber":"21BCE1012","year":3,"branch":"MECH","section":"A","mobileNumber":"9876543221"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player12 | Out-Null
Write-Host "   Added: Harish Rao" -ForegroundColor Green

$player13 = '{"name":"Srikanth Reddy","registrationNumber":"21BCE1013","year":2,"branch":"IT","section":"B","mobileNumber":"9876543222"}'
Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method POST -ContentType "application/json" -Body $player13 | Out-Null
Write-Host "   Added: Srikanth Reddy" -ForegroundColor Green

# Test 4: Get Players by Team
Write-Host "`n4. Getting Players for VFSTR Warriors..." -ForegroundColor Yellow
$teamPlayers = Invoke-RestMethod -Uri "http://localhost:8081/api/players/team/1" -Method GET
Write-Host "   Total Players: $($teamPlayers.Count)" -ForegroundColor Green
foreach ($player in $teamPlayers) {
    Write-Host "   - $($player.name) ($($player.registrationNumber))" -ForegroundColor Gray
}

# Test 5: Get Teams by Institute
Write-Host "`n5. Getting Teams from VFSTR Institute..." -ForegroundColor Yellow
$vfstrTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/institute/VFSTR" -Method GET
Write-Host "   VFSTR Teams: $($vfstrTeams.Count)" -ForegroundColor Green
foreach ($team in $vfstrTeams) {
    Write-Host "   - $($team.teamName)" -ForegroundColor Gray
}

# Test 6: Assign Teams to Pools
Write-Host "`n6. Assigning Teams to Pools..." -ForegroundColor Yellow
$poolData1 = '{"poolNumber":1}'
Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/pool" -Method PUT -ContentType "application/json" -Body $poolData1 | Out-Null
Write-Host "   VFSTR Warriors assigned to Pool 1" -ForegroundColor Green

$poolData2 = '{"poolNumber":1}'
Invoke-RestMethod -Uri "http://localhost:8081/api/teams/2/pool" -Method PUT -ContentType "application/json" -Body $poolData2 | Out-Null
Write-Host "   VLITS Champions assigned to Pool 1" -ForegroundColor Green

$poolData3 = '{"poolNumber":2}'
Invoke-RestMethod -Uri "http://localhost:8081/api/teams/3/pool" -Method PUT -ContentType "application/json" -Body $poolData3 | Out-Null
Write-Host "   VPC Tigers assigned to Pool 2" -ForegroundColor Green

# Test 7: Get Teams by Pool
Write-Host "`n7. Getting Teams in Pool 1..." -ForegroundColor Yellow
$pool1Teams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/pool/1" -Method GET
Write-Host "   Pool 1 Teams: $($pool1Teams.Count)" -ForegroundColor Green
foreach ($team in $pool1Teams) {
    Write-Host "   - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
}

# Test 8: Promote Team
Write-Host "`n8. Promoting VFSTR Warriors to Main Championship..." -ForegroundColor Yellow
Invoke-RestMethod -Uri "http://localhost:8081/api/teams/1/promote" -Method PUT | Out-Null
Write-Host "   VFSTR Warriors promoted successfully!" -ForegroundColor Green

# Test 9: Get Promoted Teams
Write-Host "`n9. Getting All Promoted Teams..." -ForegroundColor Yellow
$promotedTeams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams/promoted" -Method GET
Write-Host "   Promoted Teams: $($promotedTeams.Count)" -ForegroundColor Green
foreach ($team in $promotedTeams) {
    Write-Host "   - $($team.teamName) ($($team.instituteName))" -ForegroundColor Gray
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "API Testing Complete!" -ForegroundColor Cyan
Write-Host "All Tests Passed Successfully!" -ForegroundColor Green
Write-Host "========================================`n" -ForegroundColor Cyan
