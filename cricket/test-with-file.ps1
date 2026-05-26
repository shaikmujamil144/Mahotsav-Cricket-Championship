Write-Host "Testing with JSON file..." -ForegroundColor Cyan

$json = Get-Content -Path "test-team.json" -Raw
$headers = @{"Content-Type"="application/json"}

Write-Host "JSON Content:" -ForegroundColor Yellow
Write-Host $json -ForegroundColor Gray

Write-Host "`nSending request..." -ForegroundColor Yellow
try {
    $result = Invoke-RestMethod -Uri "http://localhost:8081/api/teams" -Method POST -Headers $headers -Body $json
    Write-Host "SUCCESS!" -ForegroundColor Green
    Write-Host "Team ID: $($result.id)" -ForegroundColor Green
    Write-Host "Team Name: $($result.teamName)" -ForegroundColor Green
    Write-Host "Institute: $($result.instituteName)" -ForegroundColor Green
} catch {
    Write-Host "FAILED!" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    Write-Host "Response: $($_.Exception.Response)" -ForegroundColor Red
}
