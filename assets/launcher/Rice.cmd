@echo off
setlocal
title Rice Injector
cd /d "%~dp0"

set "RICE_JAVA="
for /f "delims=" %%J in ('where java.exe 2^>nul') do if not defined RICE_JAVA set "RICE_JAVA=%%J"
if not defined RICE_JAVA if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "RICE_JAVA=%JAVA_HOME%\bin\java.exe"
if not defined RICE_JAVA if exist "%APPDATA%\.minecraft\runtime\java-runtime-gamma\windows-x64\java-runtime-gamma\bin\java.exe" set "RICE_JAVA=%APPDATA%\.minecraft\runtime\java-runtime-gamma\windows-x64\java-runtime-gamma\bin\java.exe"
if not defined RICE_JAVA if exist "%APPDATA%\.minecraft\runtime\jre-legacy\windows-x64\jre-legacy\bin\java.exe" set "RICE_JAVA=%APPDATA%\.minecraft\runtime\jre-legacy\windows-x64\jre-legacy\bin\java.exe"

if not defined RICE_JAVA (
    echo Rice needs Java to run. Install Java or set JAVA_HOME, then try again.
    set "RICE_CODE=1"
    goto end
)

"%RICE_JAVA%" -jar "%~dp0snowy.jar" %*
set "RICE_CODE=%ERRORLEVEL%"

:end
echo.
echo Press any key to close this window.
pause >nul
exit /b %RICE_CODE%
