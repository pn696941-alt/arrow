@echo off
setlocal
where gradle >nul 2>nul
if errorlevel 1 (
  echo [ERROR] Gradle chua duoc cai dat hoac chua them vao PATH.
  echo Hay cai Gradle 9.x ^(khuyen nghi 9.9.2^) va JDK 25 roi thu lai.
  exit /b 1
)
gradle build --stacktrace
if errorlevel 1 exit /b %errorlevel%
echo.
echo Build thanh cong! Kiem tra file .jar trong thu muc build\libs\
