@echo off
echo ========================================
echo   大学生课表 APP - Wake Down
echo ========================================
echo.
cd /d "%~dp0"

REM Check Java
java -version >nul 2>&1
if errorlevel 1 (
    echo [错误] 未检测到 Java 环境！
    echo 请先安装 Java JDK 11 或更高版本
    pause
    exit /b 1
)

echo [信息] Java 环境检测通过
echo [信息] 正在启动课表应用...
echo.

REM Run the application
java com.wakedown.courseschedule.CourseScheduleApp

echo.
echo 应用程序已退出
pause
