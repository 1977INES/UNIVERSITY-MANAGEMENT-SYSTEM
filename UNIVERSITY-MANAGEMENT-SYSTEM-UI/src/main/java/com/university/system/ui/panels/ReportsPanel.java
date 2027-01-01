package com.university.system.ui.panels;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class ReportsPanel extends JPanel {
    private final JTextArea previewArea = new JTextArea();

    public ReportsPanel(UIController controller) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_LIGHT);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("Academic Reports (Task T6)");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.PRIMARY_NAVY);
        add(title, BorderLayout.NORTH);

        JComboBox<String> cmbReport = new JComboBox<>(new String[]{
                "Official Student Semester Transcript",
                "Course Enrollment & Attendance Roster",
                "Exam Results & Pass-Rate Summary",
                "Weekly Departmental Timetable Report",
                "Academic Standing & Probation List"
        });

        JButton btnGenerate = UITheme.createPrimaryButton("Generate Report");
        JButton btnExport = UITheme.createSecondaryButton("Export to File (.txt)");

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        controls.setBackground(UITheme.BG_LIGHT);
        controls.add(new JLabel("Select Report:"));
        controls.add(cmbReport);
        controls.add(btnGenerate);
        controls.add(btnExport);

        previewArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        previewArea.setEditable(false);
        previewArea.setMargin(new Insets(12, 12, 12, 12));

        btnGenerate.addActionListener(e ->
                previewArea.setText(controller.generateReportPreview((String) cmbReport.getSelectedItem())));

        btnExport.addActionListener(e -> {
            if (previewArea.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Generate a report first before exporting.");
                return;
            }
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new java.io.File("uams_report.txt"));
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (FileWriter fw = new FileWriter(chooser.getSelectedFile())) {
                    fw.write(previewArea.getText());
                    JOptionPane.showMessageDialog(this, "Report exported successfully!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setBackground(UITheme.BG_LIGHT);
        center.add(controls, BorderLayout.NORTH);
        center.add(new JScrollPane(previewArea), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
    }
}