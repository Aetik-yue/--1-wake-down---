package com.wakedown.courseschedule;

import com.wakedown.courseschedule.ui.MainFrame;
import com.wakedown.courseschedule.util.DatabaseHelper;

import javax.swing.*;

public class CourseScheduleApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                DatabaseHelper.initializeDatabase();
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "应用程序启动失败：" + e.getMessage(),
                    "错误",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
