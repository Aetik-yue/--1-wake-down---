@echo off
chcp 65001 >nul
echo ========================================
echo   大学生课表 APP - 启动程序
echo ========================================
echo.

REM 检查 Java 是否安装
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo [错误] 未检测到 Java 环境！
    echo.
    echo 请先安装 Java JDK 11 或更高版本
    echo 下载地址：https://www.oracle.com/java/technologies/downloads/
    echo.
    pause
    exit /b 1
)

echo [信息] Java 环境检测通过
echo.

REM 创建输出目录
if not exist out mkdir out

echo [信息] 正在编译项目...
echo.

REM 编译 Java 文件
javac -encoding UTF-8 -d out -sourcepath src\main\java ^
    src\main\java\com\wakedown\courseschedule\CourseScheduleApp.java ^
    src\main\java\com\wakedown\courseschedule\model\Course.java ^
    src\main\java\com\wakedown\courseschedule\dao\CourseDAO.java ^
    src\main\java\com\wakedown\courseschedule\service\CourseService.java ^
    src\main\java\com\wakedown\courseschedule\ui\MainFrame.java ^
    src\main\java\com\wakedown\courseschedule\ui\CourseDialog.java ^
    src\main\java\com\wakedown\courseschedule\util\DatabaseHelper.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [错误] 编译失败！请检查错误信息
    echo.
    pause
    exit /b 1
)

echo [成功] 编译完成
echo.
echo [信息] 正在启动应用程序...
echo ========================================
echo.

REM 运行应用程序
java -cp out com.wakedown.courseschedule.CourseScheduleApp

echo.
echo ========================================
echo 应用程序已退出
pause
