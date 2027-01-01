package com.university.system.ui;

import com.university.system.controller.UIController;

import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }

            UIController controller = new UIController();
            new LoginFrame(controller).setVisible(true);
        });
    }
}
