package a1_2201040109;

import javax.swing.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowGUI();
            }
        });
    }
    private static void createAndShowGUI() {
        try {
            // Set system look and feel (optional - makes it look native to OS)
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // If setting look and feel fails, continue with default
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }

        // Create and show the main window
        MainWindow mainWindow = new MainWindow();
        mainWindow.setVisible(true);

        System.out.println("StudentCourseManager application started successfully!");
    }
}
