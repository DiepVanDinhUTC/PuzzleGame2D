@echo off
setlocal
cd /d "%~dp0"
if not exist classes mkdir classes
"C:\Program Files\jdk\bin\javac.exe" -encoding UTF-8 --release 8 -d classes src\Game\*.java src\Game\view\*.java src\Game\fileserver\*.java src\Game\point\*.java src\Game\sound\*.java
exit /b %errorlevel%
