package com.university.system.ui.panels;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TimetablePanel extends JPanel {
    public TimetablePanel(UIController controller) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_LIGHT);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("Weekly Course Timetable");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.PRIMARY_NAVY);
        add(title, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Day", "Time Slot", "Course Code", "Course Title", "Room", "Lecturer"}, 0);
        for (Object[] row : controller.getSampleTimetable()) {
            model.addRow(row);
        }
        JTable table = new JTable(model);
        UITheme.styleTable(table);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
