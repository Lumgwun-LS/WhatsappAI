# Cloudflare Pages Direct Upload REST API Script (Correct Multipart Encoding)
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

# Calculate 32-char MD5 hashes
$md5 = [System.Security.Cryptography.MD5]::Create()
$indexHash = [System.BitConverter]::ToString($md5.ComputeHash($indexBytes)).Replace("-","").ToLower()
$styleHash = [System.BitConverter]::ToString($md5.ComputeHash($styleBytes)).Replace("-","").ToLower()

$manifestJson = @{
    "/index.html" = $indexHash
    "/style.css"  = $styleHash
} | ConvertTo-Json -Compress

# Construct Binary Multipart Request
$boundary = "----CloudflarePagesBoundary" + [System.Guid]::NewGuid().ToString("N")
$encoding = [System.Text.Encoding]::UTF8

$stream = New-Object System.IO.MemoryStream

function Write-String($str) {
    $bytes = $encoding.GetBytes($str)
    $stream.Write($bytes, 0, $bytes.Length)
}

function Write-Bytes($bytes) {
    $stream.Write($bytes, 0, $bytes.Length)
}

# 1. Manifest part
Write-String("--$boundary`r`n")
Write-String("Content-Disposition: form-data; name=`"manifest`"`r`n")
Write-String("Content-Type: application/json`r`n`r`n")
Write-String("$manifestJson`r`n")

# 2. /index.html part (Field name must be /index.html matching manifest key)
Write-String("--$boundary`r`n")
Write-String("Content-Disposition: form-data; name=`"/index.html`"; filename=`"index.html`"`r`n")
Write-String("Content-Type: text/html`r`n`r`n")
Write-Bytes($indexBytes)
Write-String("`r`n")

# 3. /style.css part (Field name must be /style.css matching manifest key)
Write-String("--$boundary`r`n")
Write-String("Content-Disposition: form-data; name=`"/style.css`"; filename=`"style.css`"`r`n")
Write-String("Content-Type: text/css`r`n`r`n")
Write-Bytes($styleBytes)
Write-String("`r`n")

Write-String("--$boundary--`r`n")

$payloadBytes = $stream.ToArray()
$stream.Close()

$headers = @{
    "Authorization" = "Bearer $token"
}

try {
    $request = [System.Net.HttpWebRequest]::Create("https://api.cloudflare.com/client/v4/accounts/$accountId/pages/projects/$projectName/deployments")
    $request.Method = "POST"
    $request.ContentType = "multipart/form-data; boundary=$boundary"
    $request.Headers.Add("Authorization", "Bearer $token")
    $request.ContentLength = $payloadBytes.Length

    $reqStream = $request.GetRequestStream()
    $reqStream.Write($payloadBytes, 0, $payloadBytes.Length)
    $reqStream.Close()

    $response = $request.GetResponse()
    $reader = New-Object System.IO.StreamReader($response.GetResponseStream())
    $resText = $reader.ReadToEnd()

    Write-Output "`n=========================================================="
    Write-Output "  ✅ DEPLOYMENT SUCCESSFUL!"
    Write-Output "  Cloudflare Response: $resText"
    Write-Output "  Live Custom Domain: https://bizsupport.awajimaa.com"
    Write-Output "=========================================================="
} catch {
    Write-Output "Deployment error: $_"
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        Write-Output "Error Body: $($reader.ReadToEnd())"
    }
}
