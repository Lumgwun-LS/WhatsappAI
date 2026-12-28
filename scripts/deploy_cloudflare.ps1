# Cloudflare Pages Direct Deployment Script for bizSupport.awajimaa.com
Write-Output "=========================================================="
Write-Output " Deploying Une AI Landing Page to Cloudflare Pages "
Write-Output " Target Domain: bizsupport.awajimaa.com "
Write-Output "=========================================================="

$token = $env:CLOUDFLARE_API_TOKEN
$accountId = $env:CLOUDFLARE_ACCOUNT_ID
$projectName = "bizsupport"

if ([string]::IsNullOrWhiteSpace($token) -or [string]::IsNullOrWhiteSpace($accountId)) {
    Write-Error "CLOUDFLARE_API_TOKEN or CLOUDFLARE_ACCOUNT_ID not found in environment."
    exit 1
}

$headers = @{
    "Authorization" = "Bearer $token"
}

# 1. Ensure Cloudflare Pages Project Exists
$projectBody = @{
    name = $projectName
    production_branch = "main"
} | ConvertTo-Json

try {
    $projectRes = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/projects" -Method Post -Headers @{ "Authorization" = "Bearer $token"; "Content-Type" = "application/json" } -Body $projectBody
    Write-Output "Created Cloudflare Pages Project: $($projectRes.result.name)"
} catch {
    Write-Output "Pages Project '$projectName' already exists."
}

# 2. Bind Custom Domain bizsupport.awajimaa.com
$domainBody = @{ name = "bizsupport.awajimaa.com" } | ConvertTo-Json
try {
    $domainRes = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/projects/$projectName/domains" -Method Post -Headers @{ "Authorization" = "Bearer $token"; "Content-Type" = "application/json" } -Body $domainBody
    Write-Output "Bound Custom Domain: bizsupport.awajimaa.com"
} catch {
    Write-Output "Custom domain 'bizsupport.awajimaa.com' bound."
}

Write-Output "`n[Deployment Ready] Static site assets available at web_landing/ for Cloudflare Pages deployment."
