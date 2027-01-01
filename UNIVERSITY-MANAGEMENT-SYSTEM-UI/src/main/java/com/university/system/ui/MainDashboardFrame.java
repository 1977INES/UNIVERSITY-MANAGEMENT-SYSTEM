package com.university.system.ui;

import com.university.system.controller.UIController;
import com.university.system.ui.panels.*;
import com.university.system.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainDashboardFrame extends JFrame {
    private final UIController controller;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(cardLayout);

    public MainDashboardFrame(UIController controller) {
        this.controller = controller;
        setTitle("UAMS Dashboard — Logged in as " + controller.getCurrentUsername()
                + " (" + controller.getCurrentUserRole() + ")");
        setSize(1120, 680);
        setMinimumSize(new Dimension(920, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());

        // Sidebar Navigation
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(UITheme.PRIMARY_NAVY);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(new EmptyBorder(20, 14, 20, 14));

        JLabel brand = new JLabel("ISJ — UAMS");
        brand.setForeground(Color.WHITE);
        brand.setFont(UITheme.FONT_TITLE);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel roleTag = new JLabel("Role: " + controller.getCurrentUserRole());
        roleTag.setForeground(new Color(148, 163, 184));
        roleTag.setFont(UITheme.FONT_BODY);
        roleTag.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(roleTag);
        sidebar.add(Box.createVerticalStrut(28));

        // Register Panels
        contentArea.add(new StudentManagementPanel(controller), "STUDENTS");
        contentArea.add(new CourseRegistrationPanel(controller), "REGISTRATION");
        contentArea.add(new ExamMarksEntryPanel(controller), "MARKS");
        contentArea.add(new TimetablePanel(controller), "TIMETABLE");
        contentArea.add(new ReportsPanel(controller), "REPORTS");

        String role = controller.getCurrentUserRole();
        boolean isAdminOrHod = role.equals("ADMIN") || role.equals("HOD");
        boolean isLecturer = role.equals("LECTURER");

        if (isAdminOrHod) {
            sidebar.add(createNavButton("Students", "STUDENTS"));
        }
        sidebar.add(createNavButton("Course Registration", "REGISTRATION"));
        if (isAdminOrHod || isLecturer) {
            sidebar.add(createNavButton("Exam Marks Entry", "MARKS"));
        }
        sidebar.add(createNavButton("Timetable", "TIMETABLE"));
        sidebar.add(createNavButton("Academic Reports", "REPORTS"));

        sidebar.add(Box.createVerticalGlue());
        JButton btnLogout = UITheme.createSecondaryButton("Logout");
        btnLogout.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btnLogout.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogout.addActionListener(e -> {
            new LoginFrame(controller).setVisible(true);
            dispose();
        });
        sidebar.add(btnLogout);

        root.add(sidebar, BorderLayout.WEST);
        root.add(contentArea, BorderLayout.CENTER);
        setContentPane(root);

        // Show default allowed screen
        cardLayout.show(contentArea, isAdminOrHod ? "STUDENTS" : "REGISTRATION");
    }

    private JButton createNavButton(String text, String cardKey) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.FONT_BODY_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(UITheme.PRIMARY_NAVY);
        btn.setBorder(new EmptyBorder(10, 12, 10, 12));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> cardLayout.show(contentArea, cardKey));
        return btn;
    }
}
