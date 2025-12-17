@echo off
cd /d "%~dp0"

rem Compile music player sources targeting Java 8 bytecode
javac --release 8 -cp "lib/*;." src\*.java
if %errorlevel% neq 0 (
    echo Music player compilation failed.
    pause
    exit /b 1
)

rem Run the music player main class
java -cp ".;lib/*;src" App


