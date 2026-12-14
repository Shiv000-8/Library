package library;

import library.dao.UserDAO;
import library.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); } catch (Exception ignored) {}
            try {
                UserDAO.ensureDefaultAdmin();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Cannot connect to the database:\n" + e.getMessage()
                    + "\n\nRun database/schema.sql in MySQL and check db.properties.",
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
            new LoginFrame().setVisible(true);
        });
    }
}
