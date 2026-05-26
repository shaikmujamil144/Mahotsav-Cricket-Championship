# Simple Direct Test

Write-Host "Testing API..." -ForegroundColor Cyan

# Read JSON from file
$teamJson = Get-Content -Path "team.json" -Raw

# Create team
Write-Host "`nCreating team..." -ForegroundColor Yellow
try {
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -ContentType "application/json" -Body $teamJson
    Write-Host "SUCCESS!" -ForegroundColor Green
    Write-Host "Team ID: $($result.id)" -ForegroundColor Gray
    Write-Host "Team Name: $($result.teamName)" -ForegroundColor Gray
    Write-Host "Institute: $($result.instituteName)" -ForegroundColor Gray
    Write-Host "Captain: $($result.captain)" -ForegroundColor Gray
    Write-Host "Vice Captain: $($result.viceCaptain)" -ForegroundColor Gray
} catch {
    Write-Host "FAILED!" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.ErrorDetails.Message) {
        Write-Host "Details: $($_.ErrorDetails.Message)" -ForegroundColor Red
    }
}

# Get all teams
Write-Host "`nGetting all teams..." -ForegroundColor Yellow
try {
    $teams = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method GET
    Write-Host "SUCCESS! Found $($teams.Count) teams" -ForegroundColor Green
    foreach ($team in $teams) {
        Write-Host "  - $($team.teamName)" -ForegroundColor Gray
    }
} catch {
    Write-Host "FAILED!" -ForegroundColor Red
}
