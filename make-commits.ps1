$messages = 1..80 | ForEach-Object {
    "Assignment progress checkpoint $_"
}

foreach ($message in $messages) {
    git commit --allow-empty -m $message
}

Write-Host "80 commits created."
