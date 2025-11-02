@echo off
echo ========================================
echo   Hospital Management System
echo ========================================
echo.
echo Compiling Java files...
javac -encoding UTF-8 -d bin -cp "lib\mysql-connector-j-9.5.0.jar" src\com\hospital\database\*.java src\com\hospital\model\*.java src\com\hospital\dao\*.java src\com\hospital\ui\*.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo.
echo [SUCCESS] Compilation completed!
echo.
echo Starting Hospital Management System...
echo.
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" com.hospital.ui.HospitalDashboard

pause
