@echo off
cd /d "%~dp0"
chcp 65001 >nul
set FX_LIB=C:\Users\Ceren\javafx-sdk\javafx-sdk-21.0.5\lib
if not exist out\ui mkdir out\ui
javac --release 21 --module-path "%FX_LIB%" --add-modules javafx.controls -encoding UTF-8 -d out ogrenciGorevTakipSistemi\src\auth\*.java ogrenciGorevTakipSistemi\src\model\*.java ogrenciGorevTakipSistemi\src\datastructures\*.java ogrenciGorevTakipSistemi\src\storage\*.java ogrenciGorevTakipSistemi\src\ui\*.java ogrenciGorevTakipSistemi\src\Main.java
if errorlevel 1 (
    pause
    exit /b 1
)
copy /Y ogrenciGorevTakipSistemi\src\ui\style.css out\ui\style.css >nul
java --module-path "%FX_LIB%" --add-modules javafx.controls -cp out Main
