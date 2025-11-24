@echo off
cd /d "%~dp0"

REM Set JAVA_HOME
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.8.9-hotspot"
set "PATH=%JAVA_HOME%\bin;%PATH%"

REM Build and run using Maven
echo Building project...
call mvnw.cmd clean compile

if errorlevel 1 (
    echo Build failed!
    pause
    exit /b 1
)

echo Running application...
call mvnw.cmd javafx:run

pause

