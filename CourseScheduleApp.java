package com.wakedown.courseschedule;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CourseScheduleApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainFrame().setVisible(true);
        });
    }
}

class Course {
    private String name;
    private String teacher;
    private String classroom;
    private String weekDay;
    private int startSection;
    private int endSection;
    
    public Course(String name, String teacher, String classroom, String weekDay, int startSection, int endSection) {
        this.name = name;
        this.teacher = teacher;
        this.classroom = classroom;
        this.weekDay = weekDay;
        this.startSection = startSection;
        this.endSection = endSection;
    }
    
    public String getName() { return name; }
    public String getTeacher() { return teacher; }
    public String getClassroom() { return classroom; }
    public String getWeekDay() { return weekDay; }
    public int getStartSection() { return startSection; }
    public int getEndSection() { return endSection; }
}

class MainFrame extends JFrame {
    private DefaultTableModel tableModel;
    private List<Course> courses = new ArrayList<>();
    private static final String[] WEEK_DAYS = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    
    public MainFrame() {
        setTitle("大学生课表管理系统 - Wake Down");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("文件");
        JMenuItem addItem = new JMenuItem("添加课程");
        addItem.addActionListener(e -> addCourse());
        fileMenu.add(addItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        
        // Table
        String[] columns = new String[]{"节次", "周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        tableModel = new DefaultTableModel(columns, 11) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(tableModel);
        table.setRowHeight(50);
        
        // Set row numbers
        for (int i = 0; i < 11; i++) {
            tableModel.setValueAt("第" + (i+1) + "节", i, 0);
        }
        
        // Add sample data
        addSampleData();
        updateTable();
        
        add(new JScrollPane(table));
        
        // Button panel
        JPanel panel = new JPanel();
        JButton addBtn = new JButton("添加课程");
        addBtn.addActionListener(e -> addCourse());
        panel.add(addBtn);
        add(panel, BorderLayout.SOUTH);
    }
    
    private void addSampleData() {
        courses.add(new Course("高等数学", "张教授", "A101", "周一", 1, 2));
        courses.add(new Course("大学英语", "李老师", "B203", "周二", 3, 4));
        courses.add(new Course("程序设计", "王博士", "C305", "周三", 5, 6));
    }
    
    private void updateTable() {
        // Clear course cells
        for (int row = 0; row < 11; row++) {
            for (int col = 1; col <= 7; col++) {
                tableModel.setValueAt("", row, col);
            }
        }
        
        // Add courses to table
        for (Course c : courses) {
            int dayIndex = getDayIndex(c.getWeekDay());
            if (dayIndex >= 0) {
                for (int sec = c.getStartSection(); sec <= c.getEndSection(); sec++) {
                    if (sec >= 1 && sec <= 11) {
                        tableModel.setValueAt(c.getName() + "\n@" + c.getClassroom(), sec-1, dayIndex+1);
                    }
                }
            }
        }
    }
    
    private int getDayIndex(String day) {
        for (int i = 0; i < WEEK_DAYS.length; i++) {
            if (WEEK_DAYS[i].equals(day)) return i;
        }
        return -1;
    }
    
    private void addCourse() {
        String name = JOptionPane.showInputDialog(this, "课程名称:");
        if (name == null || name.trim().isEmpty()) return;
        
        String teacher = JOptionPane.showInputDialog(this, "教师:");
        String classroom = JOptionPane.showInputDialog(this, "教室:");
        
        String[] days = WEEK_DAYS;
        String day = (String) JOptionPane.showInputDialog(this, "选择星期:", "星期", 
            JOptionPane.QUESTION_MESSAGE, null, days, days[0]);
        
        String startStr = JOptionPane.showInputDialog(this, "开始节次 (1-11):", "1");
        String endStr = JOptionPane.showInputDialog(this, "结束节次 (1-11):", "2");
        
        try {
            int start = Integer.parseInt(startStr);
            int end = Integer.parseInt(endStr);
            courses.add(new Course(name, teacher, classroom, day, start, end));
            updateTable();
            JOptionPane.showMessageDialog(this, "课程添加成功!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "输入错误!");
        }
    }
}