@echo off
setlocal enabledelayedexpansion

REM Set JAVA_HOME explicitly
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.8.9-hotspot"
set "REPO=C:\Users\16479\.m2\repository"
set "PROJECT_DIR=D:\MovedFromC\DesktopProjects\School 2025\Java\JAVAFX_APP"

REM Build classpath - Include all JavaFX modules (base, graphics, controls) with both generic and platform-specific JARs
set "CP=!PROJECT_DIR!\target\classes"
set "CP=!CP!;!REPO!\org\openjfx\javafx-base\21.0.8\javafx-base-21.0.8.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-base\21.0.8\javafx-base-21.0.8-win.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-graphics\21.0.8\javafx-graphics-21.0.8.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-graphics\21.0.8\javafx-graphics-21.0.8-win.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-fxml\21.0.8\javafx-fxml-21.0.8.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-fxml\21.0.8\javafx-fxml-21.0.8-win.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-controls\21.0.8\javafx-controls-21.0.8.jar"
set "CP=!CP!;!REPO!\org\openjfx\javafx-controls\21.0.8\javafx-controls-21.0.8-win.jar"
set "CP=!CP!;!REPO!\com\mysql\mysql-connector-j\8.1.0\mysql-connector-j-8.1.0.jar"
set "CP=!CP!;!REPO!\com\google\protobuf\protobuf-java\3.21.9\protobuf-java-3.21.9.jar"

cd /d "!PROJECT_DIR!"

echo Starting Employment Application...
echo.

"!JAVA_HOME!\bin\java.exe" -cp "!CP!" Main

pause

