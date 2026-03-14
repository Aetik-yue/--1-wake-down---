package com.wakedown.courseschedule.ui;

import com.wakedown.courseschedule.model.Course;
import com.wakedown.courseschedule.service.CourseService;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;

public class CourseDialog extends JDialog {
    private final CourseService courseService = new CourseService();
    
    private JTextField nameField;
    private JTextField teacherField;
    private JTextField classroomField;
    private JComboBox<String> weekDayCombo;
    private JSpinner startWeekSpinner;
    private JSpinner endWeekSpinner;
    private JSpinner startSectionSpinner;
    private JSpinner endSectionSpinner;
    private JComboBox<String> colorCombo;
    private JTextArea notesArea;
    
    private Course editingCourse;
    private boolean saved = false;

    private static final String[] WEEK_DAYS = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    private static final String[] COLORS = {
        "#FFB6C1", "#FFD700", "#98FB98", "#87CEEB", "#DDA0DD",
        "#FFA07A", "#90EE90", "#ADD8E6", "#FFC0CB", "#FFFFE0"
    };

    public CourseDialog(Frame parent, Course course) {
        super(parent, course == null ? "添加课程" : "编辑课程", true);
        this.editingCourse = course;
        initializeUI();
        if (course != null) {
            fillCourseData();
        }
    }

    private void initializeUI() {
        setSize(500, 600);
        setLocationRelativeTo(getOwner());
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.weightx = 0.3;
        mainPanel.add(createLabel("课程名称:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        nameField = createTextField();
        mainPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("授课教师:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        teacherField = createTextField();
        mainPanel.add(teacherField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("上课教室:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        classroomField = createTextField();
        mainPanel.add(classroomField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("上课时间:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        weekDayCombo = new JComboBox<>(WEEK_DAYS);
        timePanel.add(weekDayCombo);
        timePanel.add(new JLabel("  周次:"));
        
        startWeekSpinner = createSpinner(1, 20, 1);
        timePanel.add(startWeekSpinner);
        timePanel.add(new JLabel("-"));
        
        endWeekSpinner = createSpinner(1, 20, 1);
        endWeekSpinner.setValue(16);
        timePanel.add(endWeekSpinner);
        timePanel.add(new JLabel("周"));
        
        mainPanel.add(timePanel, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("课程节次:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;

        JPanel sectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        startSectionSpinner = createSpinner(1, 11, 1);
        sectionPanel.add(startSectionSpinner);
        sectionPanel.add(new JLabel("-"));
        
        endSectionSpinner = createSpinner(1, 11, 1);
        endSectionSpinner.setValue(2);
        sectionPanel.add(endSectionSpinner);
        sectionPanel.add(new JLabel("节"));
        
        mainPanel.add(sectionPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("课程颜色:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        colorCombo = new JComboBox<>(COLORS);
        colorCombo.setSelectedIndex(3);
        mainPanel.add(colorCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.3;
        mainPanel.add(createLabel("备注:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        notesArea = new JTextArea(4, 20);
        notesArea.setLineWrap(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        mainPanel.add(notesScroll, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        
        JButton saveButton = new JButton("保存");
        saveButton.addActionListener(e -> saveCourse());
        buttonPanel.add(saveButton);

        JButton cancelButton = new JButton("取消");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Microsoft YaHei", Font.PLAIN, 13));
        return label;
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField(20);
        textField.setFont(new Font("Microsoft YaHei", Font.PLAIN, 13));
        return textField;
    }

    private JSpinner createSpinner(int min, int max, int start) {
        SpinnerNumberModel model = new SpinnerNumberModel(start, min, max, 1);
        JSpinner spinner = new JSpinner(model);
        spinner.setFont(new Font("Microsoft YaHei", Font.PLAIN, 13));
        return spinner;
    }

    private void fillCourseData() {
        nameField.setText(editingCourse.getName());
        teacherField.setText(editingCourse.getTeacher());
        classroomField.setText(editingCourse.getClassroom());
        weekDayCombo.setSelectedItem(editingCourse.getWeekDay());
        startWeekSpinner.setValue(editingCourse.getStartWeek());
        endWeekSpinner.setValue(editingCourse.getEndWeek());
        startSectionSpinner.setValue(editingCourse.getStartSection());
        endSectionSpinner.setValue(editingCourse.getEndSection());
        
        if (editingCourse.getColor() != null) {
            for (int i = 0; i < COLORS.length; i++) {
                if (COLORS[i].equals(editingCourse.getColor())) {
                    colorCombo.setSelectedIndex(i);
                    break;
                }
            }
        }
        
        if (editingCourse.getNotes() != null) {
            notesArea.setText(editingCourse.getNotes());
        }
    }

    private void saveCourse() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入课程名称", "验证错误", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Course course = editingCourse != null ? editingCourse : new Course();
            
            course.setName(name);
            course.setTeacher(teacherField.getText().trim());
            course.setClassroom(classroomField.getText().trim());
            course.setWeekDay((String) weekDayCombo.getSelectedItem());
            course.setStartWeek((Integer) startWeekSpinner.getValue());
            course.setEndWeek((Integer) endWeekSpinner.getValue());
            course.setStartSection((Integer) startSectionSpinner.getValue());
            course.setEndSection((Integer) endSectionSpinner.getValue());
            course.setColor((String) colorCombo.getSelectedItem());
            course.setNotes(notesArea.getText().trim());

            if (editingCourse == null) {
                courseService.addCourse(course);
                JOptionPane.showMessageDialog(this, "课程添加成功！");
            } else {
                courseService.updateCourse(course);
                JOptionPane.showMessageDialog(this, "课程更新成功！");
            }

            saved = true;
            dispose();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "保存失败：" + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return saved;
    }
}
