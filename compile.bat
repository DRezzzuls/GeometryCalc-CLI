@echo off
chcp 65001 >nul
setlocal

set OUT_DIR=out
set SRC_DIR=src

echo Компиляция проекта...

if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"

dir /s /b "%SRC_DIR%\*.java" > sources.txt

javac -encoding UTF-8 -d "%OUT_DIR%" @sources.txt

if errorlevel 1 (
    echo.
    echo Ошибка компиляции!
    del sources.txt
    exit /b 1
)

del sources.txt
echo.
echo Компиляция успешна. Байт-код в каталоге "%OUT_DIR%".
endlocal

