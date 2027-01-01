package com.university.system.ui.panels;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementPanel extends JPanel {
    private final DefaultTableModel tableModel;
    private final JTextField txtMatricule = new JTextField(12);
    private final JTextField txtName = new JTextField(18);
    private final JComboBox<String> cmbProgramme = new JComboBox<>(
            new String[]{"B.Eng Software Eng.", "B.Eng Cybersecurity", "B.Eng Data Science"});
    private final JComboBox<String> cmbLevel = new JComboBox<>(new String[]{"Level 1", "Level 2", "Level 3", "Level 4"});
    private final JTextField txtEmail = new JTextField(18);

    public StudentManagementPanel(UIController controller) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UITheme.BG_LIGHT);
        setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("Student Management");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.PRIMARY_NAVY);
        add(title, BorderLayout.NORTH);

        // Form Card
        JPanel formPanel = new JPanel(new GridLayout(2, 5, 10, 8));
        formPanel.setBackground(UITheme.SURFACE_WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_GRAY),
                new EmptyBorder(14, 16, 14, 16)));

        formPanel.add(new JLabel("Matricule:"));
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(new JLabel("Programme:"));
        formPanel.add(new JLabel("Level:"));
        formPanel.add(new JLabel("Email:"));

        formPanel.add(txtMatricule);
        formPanel.add(txtName);
        formPanel.add(cmbProgramme);
        formPanel.add(cmbLevel);
        formPanel.add(txtEmail);

        // Table
        tableModel = new DefaultTableModel(
                new String[]{"Matricule", "Full Name", "Programme", "Level", "Email"}, 0);
        for (Object[] row : controller.getSampleStudents()) {
            tableModel.addRow(row);
        }
        JTable table = new JTable(tableModel);
        UITheme.styleTable(table);

        JButton btnAdd = UITheme.createPrimaryButton("Add Student");
        JButton btnDelete = UITheme.createSecondaryButton("Remove Selected");

        btnAdd.addActionListener(e -> addStudent());
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) tableModel.removeRow(row);
            else JOptionPane.showMessageDialog(this, "Select a student row first.");
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setBackground(UITheme.BG_LIGHT);
        actions.add(btnDelete);
        actions.add(btnAdd);

        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setBackground(UITheme.BG_LIGHT);
        center.add(formPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        center.add(actions, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);
    }

    private void addStudent() {
        String mat = txtMatricule.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();

        if (mat.isEmpty() || name.isEmpty() || !email.contains("@")) {
            JOptionPane.showMessageDialog(this,
                    "Matricule, full name, and a valid email address are required.",
                    "Input Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        tableModel.addRow(new Object[]{mat, name, cmbProgramme.getSelectedItem(), cmbLevel.getSelectedItem(), email});
        txtMatricule.setText("");
        txtName.setText("");
        txtEmail.setText("");
    }
}
