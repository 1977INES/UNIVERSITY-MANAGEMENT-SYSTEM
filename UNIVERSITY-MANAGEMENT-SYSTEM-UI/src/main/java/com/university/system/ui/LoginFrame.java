package com.university.system.ui;

import com.university.system.controller.UIController;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final UIController controller;
    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);
    private final JComboBox<String> cmbRole = new JComboBox<>(new String[]{"ADMIN", "HOD", "LECTURER", "STUDENT"});

    public LoginFrame(UIController controller) {
        this.controller = controller;
        setTitle("ISJ University Academic Management System — Login");
        setSize(440, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_LIGHT);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PRIMARY_NAVY);
        header.setBorder(new EmptyBorder(20, 24, 20, 24));

        JLabel title = new JLabel("University Academic Management System");
        title.setForeground(Color.WHITE);
        title.setFont(UITheme.FONT_SUBTITLE);

        JLabel subtitle = new JLabel("Institut Saint Jean (ISJ) — Academic Portal");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setFont(UITheme.FONT_BODY);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.SURFACE_WHITE);
        form.setBorder(new EmptyBorder(24, 32, 24, 32));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        form.add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        form.add(txtPassword, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Role (RBAC):"), gbc);
        gbc.gridx = 1;
        form.add(cmbRole, gbc);

        JButton btnLogin = UITheme.createPrimaryButton("Sign In");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 8, 4, 8);
        form.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> handleLogin());
        getRootPane().setDefaultButton(btnLogin);

        root.add(header, BorderLayout.NORTH);
        root.add(form, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void handleLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String role = (String) cmbRole.getSelectedItem();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both username and password.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (controller.authenticate(user, pass, role)) {
            MainDashboardFrame dashboard = new MainDashboardFrame(controller);
            dashboard.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid credentials. Please try again.",
                    "Authentication Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
