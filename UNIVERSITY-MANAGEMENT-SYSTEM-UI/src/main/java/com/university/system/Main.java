package com.university.system;

import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

    public class Main {

        public static void main(String[] args) {

            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(
                        null,
                        "Welcome to University Academic Management System!",
                        "University Management System",
                        JOptionPane.INFORMATION_MESSAGE
                );
            });
        }
    }

