$ErrorActionPreference = 'Stop'
$projectDir = $PSScriptRoot
$testDir = Join-Path ([System.IO.Path]::GetTempPath()) ('PuzzleGame-tests-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path $testDir | Out-Null
Push-Location $projectDir
try {
    & "$projectDir\BuildGame.cmd"
    if ($LASTEXITCODE -ne 0) { throw 'Game compilation failed.' }
    & 'C:\Program Files\jdk\bin\javac.exe' -encoding UTF-8 -cp "$projectDir\classes;$projectDir" -d $testDir "$projectDir\tests\GameRegressionTest.java"
    if ($LASTEXITCODE -ne 0) { throw 'Test compilation failed.' }
    Copy-Item -LiteralPath "$projectDir\DuLieu.txt", "$projectDir\anh1.png", "$projectDir\anh2.png", "$projectDir\move.wav", "$projectDir\soundgame2.wav" -Destination $testDir
    Copy-Item -LiteralPath "$projectDir\Pic" -Destination $testDir -Recurse
    Set-Location $testDir
    & 'C:\Program Files\jdk\bin\java.exe' -cp "$testDir;$projectDir\classes;$projectDir" Game.view.GameRegressionTest
    if ($LASTEXITCODE -ne 0) { throw 'Regression tests failed.' }
} finally {
    Pop-Location
    Write-Output "Test artifacts: $testDir"
}
