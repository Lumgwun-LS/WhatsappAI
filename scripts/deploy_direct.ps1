# Cloudflare Pages Direct Upload REST API Script (32-char MD5 hashes)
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

# Build Manifest JSON
$manifest = @{
    "/index.html" = $indexHash
    "/style.css"  = $styleHash
} | ConvertTo-Json

# Construct Multipart Form Data
$boundary = "---------------------------" + [System.Guid]::NewGuid().ToString("N")
$LF = "`r`n"
$bodyLines = @()

# Add manifest part
$bodyLines += "--$boundary"
$bodyLines += 'Content-Disposition: form-data; name="manifest"'
$bodyLines += 'Content-Type: application/json'
$bodyLines += ''
$bodyLines += $manifest

# Add file parts keyed by MD5 hash
$bodyLines += "--$boundary"
$bodyLines += "Content-Disposition: form-data; name=`"$indexHash`"; filename=`"index.html`""
$bodyLines += 'Content-Type: text/html'
$bodyLines += ''
$bodyLines += [System.Text.Encoding]::UTF8.GetString($indexBytes)

$bodyLines += "--$boundary"
$bodyLines += "Content-Disposition: form-data; name=`"$styleHash`"; filename=`"style.css`""
$bodyLines += 'Content-Type: text/css'
$bodyLines += ''
$bodyLines += [System.Text.Encoding]::UTF8.GetString($styleBytes)

$bodyLines += "--$boundary--"
$bodyPayload = $bodyLines -join $LF

$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type"  = "multipart/form-data; boundary=$boundary"
}

try {
    $response = Invoke-RestMethod -Uri "https://api.cloudflare.com/client/v4/accounts/$accountId/pages/projects/$projectName/deployments" -Method Post -Headers $headers -Body $bodyPayload
    Write-Output "✅ DEPLOYMENT SUCCESSFUL!"
    Write-Output "Deployment URL: $($response.result.url)"
    Write-Output "Live Subdomain: https://bizsupport.pages.dev"
    Write-Output "Live Custom Domain: https://bizsupport.awajimaa.com"
} catch {
    Write-Output "Deployment Exception: $_"
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        Write-Output "Response Error Body: $($reader.ReadToEnd())"
    }
}
