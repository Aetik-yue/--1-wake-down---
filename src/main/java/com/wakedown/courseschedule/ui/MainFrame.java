package com.wakedown.courseschedule.ui;

import com.wakedown.courseschedule.model.Course;
import com.wakedown.courseschedule.service.CourseService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainFrame extends JFrame {
    private final CourseService courseService = new CourseService();
    private JTable scheduleTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    private static final String[] WEEK_DAYS = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    private static final int MAX_SECTIONS = 11;

    public MainFrame() {
        initializeUI();
        loadSchedule();
    }

    private void initializeUI() {
        setTitle("大学生课表管理系统 - Wake Down");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("文件");
        JMenuItem addCourseItem = new JMenuItem("添加课程");
        addCourseItem.addActionListener(e -> openCourseDialog(null));
        fileMenu.add(addCourseItem);
        
        JMenuItem refreshItem = new JMenuItem("刷新");
        refreshItem.addActionListener(e -> loadSchedule());
        fileMenu.add(refreshItem);
        
        fileMenu.addSeparator();
        
        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = new String[]{"节次/星期"];
        columnNames = java.util.Arrays.copyOf(columnNames, WEEK_DAYS.length + 1);
        System.arraycopy(WEEK_DAYS, 0, columnNames, 1, WEEK_DAYS.length);

        tableModel = new DefaultTableModel(columnNames, MAX_SECTIONS) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        scheduleTable = new JTable(tableModel);
        scheduleTable.setRowHeight(60);
        scheduleTable.getTableHeader().setReorderingAllowed(false);
        scheduleTable.setDefaultRenderer(Object.class, new CourseCellRenderer());
        scheduleTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        scheduleTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = scheduleTable.rowAtPoint(evt.getPoint());
                int col = scheduleTable.columnAtPoint(evt.getPoint());
                if (row >= 0 && col > 0 && evt.getClickCount() == 2) {
                    Course course = getCourseAtPosition(row, col);
                    if (course != null) {
                        int option = JOptionPane.showConfirmDialog(
                            MainFrame.this,
                            "查看/编辑：" + course.getName() + "\n\n双击查看详情",
                            "课程操作",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE);
                        if (option == JOptionPane.YES_OPTION) {
                            openCourseDialog(course);
                        }
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(scheduleTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel sidePanel = new JPanel(new GridLayout(0, 1, 5, 5));
        
        JButton addButton = new JButton("添加课程");
        addButton.addActionListener(e -> openCourseDialog(null));
        sidePanel.add(addButton);

        JButton editButton = new JButton("编辑选中课程");
        editButton.addActionListener(e -> {
            int selectedRow = scheduleTable.getSelectedRow();
            int selectedCol = scheduleTable.getSelectedColumn();
            if (selectedRow >= 0 && selectedCol > 0) {
                Course course = getCourseAtPosition(selectedRow, selectedCol);
                if (course != null) {
                    openCourseDialog(course);
                }
            } else {
                JOptionPane.showMessageDialog(this, "请先选择要编辑的课程");
            }
        });
        sidePanel.add(editButton);

        JButton deleteButton = new JButton("删除选中课程");
        deleteButton.addActionListener(e -> {
            int selectedRow = scheduleTable.getSelectedRow();
            int selectedCol = scheduleTable.getSelectedColumn();
            if (selectedRow >= 0 && selectedCol > 0) {
                Course course = getCourseAtPosition(selectedRow, selectedCol);
                if (course != null) {
                    int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "确定要删除课程：" + course.getName() + "？",
                        "确认删除",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                    if (confirm == JOptionPane.YES_OPTION) {
                        try {
                            courseService.deleteCourse(course.getId());
                            loadSchedule();
                            JOptionPane.showMessageDialog(this, "课程已删除");
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(this, "删除失败：" + ex.getMessage());
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "请先选择要删除的课程");
            }
        });
        sidePanel.add(deleteButton);

        JButton clearAllButton = new JButton("清空所有课程");
        clearAllButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要清空所有课程吗？此操作不可恢复！",
                "确认清空",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    List<Course> allCourses = courseService.getAllCourses();
                    for (Course course : allCourses) {
                        courseService.deleteCourse(course.getId());
                    }
                    loadSchedule();
                    JOptionPane.showMessageDialog(this, "所有课程已清空");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "清空失败：" + ex.getMessage());
                }
            }
        });
        sidePanel.add(clearAllButton);

        statusLabel = new JLabel("就绪");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        sidePanel.add(statusLabel);

        mainPanel.add(sidePanel, BorderLayout.EAST);

        setRowNumbers();
        add(mainPanel);
    }

    private void setRowNumbers() {
        for (int i = 0; i < MAX_SECTIONS; i++) {
            tableModel.setValueAt("第" + (i + 1) + "节", i, 0);
        }
    }

    private void loadSchedule() {
        try {
            tableModel.setRowCount(0);
            setRowNumbers();
            
            List<Course> courses = courseService.getAllCourses();
            
            for (Course course : courses) {
                int dayIndex = getDayIndex(course.getWeekDay());
                int startSection = course.getStartSection() - 1;
                int endSection = course.getEndSection() - 1;
                
                if (dayIndex >= 0 && startSection >= 0 && endSection < MAX_SECTIONS) {
                    for (int section = startSection; section <= endSection; section++) {
                        tableModel.setValueAt(course, section, dayIndex + 1);
                    }
                }
            }
            
            statusLabel.setText("已加载 " + courses.size() + " 门课程");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "加载课表失败：" + e.getMessage());
            statusLabel.setText("加载失败");
        }
    }

    private int getDayIndex(String weekDay) {
        for (int i = 0; i < WEEK_DAYS.length; i++) {
            if (WEEK_DAYS[i].equals(weekDay)) {
                return i;
            }
        }
        return -1;
    }

    private Course getCourseAtPosition(int row, int col) {
        Object value = tableModel.getValueAt(row, col);
        if (value instanceof Course) {
            return (Course) value;
        }
        return null;
    }

    private void openCourseDialog(Course course) {
        CourseDialog dialog = new CourseDialog(this, course);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            loadSchedule();
        }
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(
            this,
            "大学生课表管理系统\n\n" +
            "版本：1.0.0\n" +
            "作者：Wake Down Team\n\n" +
            "功能特点：\n" +
            "• 添加、编辑、删除课程\n" +
            "• 可视化课表展示\n" +
            "• 课程冲突检测\n" +
            "• 数据本地存储\n\n" +
            "© 2026 All Rights Reserved",
            "关于",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private class CourseCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            if (value instanceof Course) {
                Course course = (Course) value;
                setText(course.getName() + "\n@" + course.getClassroom());
                setHorizontalAlignment(JLabel.CENTER);
                setVerticalAlignment(JLabel.CENTER);
                
                if (course.getColor() != null && !course.getColor().isEmpty()) {
                    try {
                        setBackground(Color.decode(course.getColor()));
                    } catch (NumberFormatException e) {
                        setBackground(Color.WHITE);
                    }
                } else {
                    setBackground(getRandomColor(course.getName()));
                }
                
                setForeground(Color.BLACK);
                setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
            } else {
                setText("");
                setBackground(Color.WHITE);
                setBorder(null);
            }
            
            if (isSelected) {
                setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
            }
            
            return this;
        }

        private Color getRandomColor(String seed) {
            int hash = seed.hashCode();
            int r = (Math.abs((hash >> 16) & 0xFF) % 100) + 155;
            int g = (Math.abs((hash >> 8) & 0xFF) % 100) + 155;
            int b = (Math.abs(hash & 0xFF) % 100) + 155;
            return new Color(r, g, b);
        }
    }
}
