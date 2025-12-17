@echo off
cd /d "%~dp0"
REM Compile all Java sources targeting Java 8 bytecode so they run on your Java 8 runtime
javac --release 8 *.java
if %errorlevel% neq 0 (
    echo Compilation failed
    pause
    exit /b 1
)

REM Run the main SysDrv95 GUI
java SysDrv95GUI
pause