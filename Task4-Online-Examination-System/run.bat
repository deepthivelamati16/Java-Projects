@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
echo Compiling Online Examination System...
javac -encoding UTF-8 -d out src\*.java
if errorlevel 1 (
    echo Compilation failed. Check that a JDK is installed and javac is on PATH.
    exit /b 1
)
set "DURATION=%~1"
if "%DURATION%"=="" set "DURATION=300"
echo Starting exam with %DURATION% seconds...
java -cp out Main %DURATION%
endlocal
