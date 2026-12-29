# Cloudflare Pages Official 3-Step Direct Upload API Script
Write-Output "=========================================================="
Write-Output " Deploying web_landing assets to Cloudflare Pages "
Write-Output " Project: bizsupport | Domain: bizsupport.awajimaa.com "
Write-Output "=========================================================="

$token = [System.Environment]::GetEnvironmentVariable("CLOUDFLARE_API_TOKEN", "Machine")
if ([string]::IsNullOrWhiteSpace($token)) {
    $token = [System.Environment]::GetEnvironmentVariable("CLOUDFLARE_API_TOKEN", "User")
}
$accountId = [System.Environment]::GetEnvironmentVariable("CLOUDFLARE_ACCOUNT_ID", "Machine")
if ([string]::IsNullOrWhiteSpace($accountId)) {
    $accountId = [System.Environment]::GetEnvironmentVariable("CLOUDFLARE_ACCOUNT_ID", "User")
}

$projectName = "bizsupport"

# Read file contents
$indexPath = "C:\Users\pc\AndroidStudioProjects\WhatsappAI\web_landing\index.html"
$stylePath = "C:\Users\pc\AndroidStudioProjects\WhatsappAI\web_landing\style.css"

$indexBytes = [System.IO.File]::ReadAllBytes($indexPath)
$styleBytes = [System.IO.File]::ReadAllBytes($stylePath)

# Calculate 32-char MD5 hashes required by Cloudflare Direct Upload API
$md5 = [System.Security.Cryptography.MD5]::Create()
$indexHash = [System.BitConverter]::ToString($md5.ComputeHash($indexBytes)).Replace("-","").ToLower()
$styleHash = [System.BitConverter]::ToString($md5.ComputeHash($styleBytes)).Replace("-","").ToLower()

$authHeaders = @{
    "Authorization" = "Bearer $token"
    "Content-Type"  = "application/json"
}

# Step 1: Check Missing Assets
Write-Output "`n[Step 1/3] Checking missing assets with Cloudflare..."
$checkBody = @{ hashes = @($indexHash, $styleHash) } | ConvertTo-Json
$missingRes = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/assets/check-missing" -Method Post -Headers $authHeaders -Body $checkBody

Write-Output "Missing assets count: $($missingRes.result.Count)"

# Step 2: Upload Missing Assets
if ($missingRes.result.Count -gt 0) {
    Write-Output "`n[Step 2/3] Uploading asset payloads to Cloudflare..."
    $uploadPayload = @(
        @{
            key = $indexHash
            value = [System.Convert]::ToBase64String($indexBytes)
            base64 = $true
            metadata = @{ contentType = "text/html" }
        },
        @{
            key = $styleHash
            value = [System.Convert]::ToBase64String($styleBytes)
            base64 = $true
            metadata = @{ contentType = "text/css" }
        }
    ) | ConvertTo-Json -Depth 5

    $uploadRes = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/assets/upload" -Method Post -Headers $authHeaders -Body $uploadPayload
    Write-Output "Asset upload response: $($uploadRes.success)"
} else {
    Write-Output "Assets already cached on Cloudflare."
}

# Step 3: Create Deployment with Manifest
Write-Output "`n[Step 3/3] Creating Cloudflare Pages deployment..."
$manifestJson = @{
    "/index.html" = $indexHash
    "/style.css"  = $styleHash
} | ConvertTo-Json -Compress

$boundary = "---------------------------" + [System.Guid]::NewGuid().ToString("N")
$LF = "`r`n"
$bodyLines = @()
$bodyLines += "--$boundary"
$bodyLines += 'Content-Disposition: form-data; name="manifest"'
$bodyLines += 'Content-Type: application/json'
$bodyLines += ''
$bodyLines += $manifestJson
$bodyLines += "--$boundary--"
$multipartPayload = $bodyLines -join $LF

$multipartHeaders = @{
    "Authorization" = "Bearer $token"
    "Content-Type"  = "multipart/form-data; boundary=$boundary"
}

try {
    $deployRes = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/projects/$projectName/deployments" -Method Post -Headers $multipartHeaders -Body $multipartPayload
    Write-Output "`n=========================================================="
    Write-Output "  ✅ DEPLOYMENT SUCCESSFUL!"
    Write-Output "  Deployment URL: $($deployRes.result.url)"
    Write-Output "  Live Subdomain: https://bizsupport.pages.dev"
    Write-Output "  Live Custom Domain: https://bizsupport.awajimaa.com"
    Write-Output "=========================================================="
} catch {
    Write-Output "Deployment error: $_"
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        Write-Output "Error Response: $($reader.ReadToEnd())"
    }
}
