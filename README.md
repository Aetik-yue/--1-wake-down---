# 大学生课表 APP

基于 Java Swing 开发的大学生课表管理系统

## 功能特点

- 📚 课程管理：添加、编辑、删除课程
- 📅 可视化课表：直观的周课表展示
- 🎨 颜色标记：为不同课程设置不同颜色
- 💾 本地存储：使用 SQLite 数据库存储数据
- 🔍 课程冲突检测：自动检测时间冲突
- 📝 课程备注：支持添加课程备注信息

## 技术栈

- **语言**: Java 11+
- **GUI 框架**: Java Swing
- **数据库**: SQLite
- **构建工具**: Maven
- **依赖管理**: Maven

## 项目结构

```
课程表 APP/
├── pom.xml                                    # Maven 配置文件
├── src/main/java/com/wakedown/courseschedule/
│   ├── CourseScheduleApp.java                # 主应用程序入口
│   ├── model/
│   │   └── Course.java                       # 课程数据模型
│   ├── dao/
│   │   └── CourseDAO.java                    # 数据访问层
│   ├── service/
│   │   └── CourseService.java                # 业务逻辑层
│   ├── ui/
│   │   ├── MainFrame.java                    # 主窗口
│   │   └── CourseDialog.java                 # 课程编辑对话框
│   └── util/
│       └── DatabaseHelper.java               # 数据库工具类
```

## 安装和运行

### 前置要求

1. Java JDK 11 或更高版本
2. Maven 3.6+

### 编译项目

```bash
mvn clean compile
```

### 打包项目

```bash
mvn clean package
```

### 运行应用程序

**方式 1: 使用 Maven**
```bash
mvn exec:java -Dexec.mainClass="com.wakedown.courseschedule.CourseScheduleApp"
```

**方式 2: 使用 JAR 文件**
```bash
java -jar target/course-schedule-app-1.0.0.jar
```

**方式 3: 直接运行 Java**
```bash
java -cp "src/main/java;target/classes" com.wakedown.courseschedule.CourseScheduleApp
```

## 使用说明

### 添加课程

1. 点击"添加课程"按钮
2. 填写课程信息：
   - 课程名称（必填）
   - 授课教师
   - 上课教室
   - 上课时间（星期几、周次、节次）
   - 选择课程颜色
   - 添加备注（可选）
3. 点击"保存"

### 编辑课程

- **方式 1**: 在课表中双击课程格子
- **方式 2**: 选中课程后点击"编辑选中课程"按钮

### 删除课程

- **方式 1**: 选中课程后点击"删除选中课程"按钮
- **方式 2**: 右键菜单（后续版本）

### 清空所有课程

点击"清空所有课程"按钮（谨慎操作，不可恢复）

## 数据库

应用程序会在首次运行时自动创建 SQLite 数据库文件 `course_schedule.db`，存储位置为应用程序根目录。

### 数据表结构

```sql
CREATE TABLE courses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    teacher TEXT,
    classroom TEXT,
    week_day TEXT NOT NULL,
    start_week INTEGER NOT NULL,
    end_week INTEGER NOT NULL,
    start_section INTEGER NOT NULL,
    end_section INTEGER NOT NULL,
    color TEXT,
    notes TEXT
);
```

## 快捷键

- `Ctrl+R`: 刷新课表
- `Delete`: 删除选中的课程
- `Enter`: 编辑选中的课程

## 开发计划

- [ ] 导入/导出课表数据（JSON/Excel）
- [ ] 课程提醒功能
- [ ] 多课表支持
- [ ] 打印课表功能
- [ ] 课程成绩管理
- [ ] 空教室查询

## 常见问题

**Q: 为什么课程显示不出来？**
A: 请检查课程的周次和节次设置是否正确，确保在 1-11 节范围内。

**Q: 数据库文件在哪里？**
A: 数据库文件 `course_schedule.db` 位于应用程序根目录。

**Q: 可以自定义课程颜色吗？**
A: 当前版本提供预设颜色，后续版本将支持自定义颜色选择器。

## 作者

## Aetik作品

## 许可证

MIT License

## 更新日志

### v1.0.0 (2026-03-14)
- ✨ 初始版本发布
- ✅ 基础课程管理功能
- ✅ 可视化课表展示
- ✅ SQLite 数据存储
