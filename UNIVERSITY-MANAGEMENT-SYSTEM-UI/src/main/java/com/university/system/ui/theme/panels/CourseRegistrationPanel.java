package com.university.system.ui.panels;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseRegistrationPanel extends JPanel {
    private static final int MAX_CREDITS = 30;
    private int currentCredits = 0;
    private final JLabel lblCreditStatus = new JLabel("Registered Credits: 0 / 30");

    public CourseRegistrationPanel(UIController controller) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_LIGHT);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.BG_LIGHT);
        JLabel title = new JLabel("Semester Course Registration");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.PRIMARY_NAVY);
        lblCreditStatus.setFont(UITheme.FONT_SUBTITLE);
        lblCreditStatus.setForeground(UITheme.ACCENT_BLUE);
        header.add(title, BorderLayout.WEST);
        header.add(lblCreditStatus, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        DefaultTableModel availableModel = new DefaultTableModel(
                new String[]{"Code", "Course Title", "Credits", "Lecturer", "Prerequisite"}, 0);
        for (Object[] row : controller.getSampleCourseOfferings()) {
            availableModel.addRow(row);
        }
        JTable availableTable = new JTable(availableModel);
        UITheme.styleTable(availableTable);

        DefaultTableModel registeredModel = new DefaultTableModel(
                new String[]{"Code", "Course Title", "Credits", "Status"}, 0);
        JTable registeredTable = new JTable(registeredModel);
        UITheme.styleTable(registeredTable);

        JButton btnEnroll = UITheme.createPrimaryButton("Enroll in Selected Course");
        btnEnroll.addActionListener(e -> {
            int row = availableTable.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Select a course offering to enroll.");
                return;
            }
            int credits = Integer.parseInt(availableModel.getValueAt(row, 2).toString());
            if (currentCredits + credits > MAX_CREDITS) {
                JOptionPane.showMessageDialog(this,
                        "Credit limit exceeded! Maximum allowed is " + MAX_CREDITS + " credits (BR1).",
                        "Business Rule Violation", JOptionPane.ERROR_MESSAGE);
                return;
            }
            currentCredits += credits;
            lblCreditStatus.setText("Registered Credits: " + currentCredits + " / " + MAX_CREDITS);
            registeredModel.addRow(new Object[]{
                    availableModel.getValueAt(row, 0),
                    availableModel.getValueAt(row, 1),
                    credits,
                    "ENROLLED"
            });
        });

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(availableTable), new JScrollPane(registeredTable));
        split.setResizeWeight(0.55);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(UITheme.BG_LIGHT);
        footer.add(btnEnroll);

        add(split, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }
}
