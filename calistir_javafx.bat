@echo off
cd /d "%~dp0"
chcp 65001 >nul

set "FX_LIB="
if defined PATH_TO_FX if exist "%PATH_TO_FX%\javafx.controls.jar" set "FX_LIB=%PATH_TO_FX%"
if not defined FX_LIB if exist "%USERPROFILE%\javafx-sdk\javafx-sdk-21.0.5\lib\javafx.controls.jar" set "FX_LIB=%USERPROFILE%\javafx-sdk\javafx-sdk-21.0.5\lib"
if not defined FX_LIB if exist "%USERPROFILE%\javafx-sdk-21.0.5\lib\javafx.controls.jar" set "FX_LIB=%USERPROFILE%\javafx-sdk-21.0.5\lib"
if not defined FX_LIB if exist "%USERPROFILE%\javafx-sdk\lib\javafx.controls.jar" set "FX_LIB=%USERPROFILE%\javafx-sdk\lib"
if not defined FX_LIB if exist "C:\javafx\javafx-sdk-21.0.5\lib\javafx.controls.jar" set "FX_LIB=C:\javafx\javafx-sdk-21.0.5\lib"
if not defined FX_LIB if exist "C:\javafx-sdk-21.0.5\lib\javafx.controls.jar" set "FX_LIB=C:\javafx-sdk-21.0.5\lib"
if not defined FX_LIB if exist "C:\javafx-sdk\lib\javafx.controls.jar" set "FX_LIB=C:\javafx-sdk\lib"
if not defined FX_LIB if exist "C:\Program Files\Java\javafx-sdk-21.0.5\lib\javafx.controls.jar" set "FX_LIB=C:\Program Files\Java\javafx-sdk-21.0.5\lib"

if not defined FX_LIB (
    echo JavaFX SDK bulunamadi.
    echo Lutfen JavaFX SDK 21 indirip PATH_TO_FX ortam degiskenine ekleyin veya bu dosyada FX_LIB yolunu ayarlayin.
    pause
    exit /b 1
)

if not exist out\ui mkdir out\ui
javac --release 21 --module-path "%FX_LIB%" --add-modules javafx.controls -encoding UTF-8 -d out ogrenciGorevTakipSistemi\src\auth\*.java ogrenciGorevTakipSistemi\src\model\*.java ogrenciGorevTakipSistemi\src\datastructures\*.java ogrenciGorevTakipSistemi\src\storage\*.java ogrenciGorevTakipSistemi\src\ui\*.java ogrenciGorevTakipSistemi\src\Main.java
if errorlevel 1 (
    pause
    exit /b 1
)
copy /Y ogrenciGorevTakipSistemi\src\ui\style.css out\ui\style.css >nul
java --module-path "%FX_LIB%" --add-modules javafx.controls -cp out Main
