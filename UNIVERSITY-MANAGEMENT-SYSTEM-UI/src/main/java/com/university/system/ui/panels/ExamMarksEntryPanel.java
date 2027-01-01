package com.university.system.ui.panels;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExamMarksEntryPanel extends JPanel {
    private boolean isPublished = false;

    public ExamMarksEntryPanel(UIController controller) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_LIGHT);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("Examination Marks Entry & Publishing");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.PRIMARY_NAVY);
        add(title, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Matricule", "Student Name", "CA (0-30)", "Exam (0-70)", "Total", "Grade", "GP", "Status"}, 0);
        for (Object[] row : controller.getSampleMarks()) {
            model.addRow(row);
        }
        JTable table = new JTable(model);
        UITheme.styleTable(table);

        JButton btnRecalculate = UITheme.createSecondaryButton("Validate & Recalculate Grades");
        JButton btnPublish = UITheme.createPrimaryButton("Publish & Lock Results");

        btnRecalculate.addActionListener(e -> {
            if (isPublished) {
                JOptionPane.showMessageDialog(this, "Results are PUBLISHED and locked (BR5).",
                        "Locked", JOptionPane.WARNING_MESSAGE);
                return;
            }
            for (int i = 0; i < model.getRowCount(); i++) {
                try {
                    double ca = Double.parseDouble(model.getValueAt(i, 2).toString());
                    double exam = Double.parseDouble(model.getValueAt(i, 3).toString());
                    if (ca < 0 || ca > 30 || exam < 0 || exam > 70) {
                        JOptionPane.showMessageDialog(this,
                                "Row " + (i + 1) + ": CA must be 0–30 and Exam must be 0–70 (BR4).",
                                "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    double total = ca + exam;
                    String letter = controller.computeGradeLetter(total);
                    double gp = controller.computeGradePoint(letter);
                    model.setValueAt(total, i, 4);
                    model.setValueAt(letter, i, 5);
                    model.setValueAt(gp, i, 6);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Marks must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "All marks validated and grades recalculated.");
        });

        btnPublish.addActionListener(e -> {
            isPublished = true;
            for (int i = 0; i < model.getRowCount(); i++) {
                model.setValueAt("PUBLISHED", i, 7);
            }
            JOptionPane.showMessageDialog(this, "Semester results are now PUBLISHED and locked.");
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setBackground(UITheme.BG_LIGHT);
        actions.add(btnRecalculate);
        actions.add(btnPublish);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
    }
}
