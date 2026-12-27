@echo off
chcp 65001 >nul
setlocal

set OUT_DIR=out
set MAIN_CLASS=main.App

if not exist "%OUT_DIR%\main\App.class" (
    echo Класс "%MAIN_CLASS%" не найден. Сначала выполните compile.bat
    exit /b 1
)

echo Запуск приложения...
java -cp "%OUT_DIR%" %MAIN_CLASS%

endlocal

