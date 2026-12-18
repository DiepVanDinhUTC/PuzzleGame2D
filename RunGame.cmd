@echo off
cd /d "%~dp0"
call BuildGame.cmd
if errorlevel 1 (
    pause
    exit /b 1
)
"C:\Program Files\jdk\bin\java.exe" -cp "classes;." Game.game
if errorlevel 1 pause
