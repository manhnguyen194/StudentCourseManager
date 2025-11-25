package a1_2201040109;

import javax.swing.*;
import java.awt.*;

public class AddStudentDialog extends JDialog {
    private DatabaseManager dbManager;
    private JTextField txtStudentId;
    private JTextField txtFullName;
    private JButton btnSave;
    private JButton btnCancel;

    public AddStudentDialog(JFrame parent, DatabaseManager dbManager) {
        super(parent, "Add Student", true);
        this.dbManager = dbManager;
        initializeUI();
    }

    private void initializeUI() {
        setSize(400, 200);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Padding around components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //STUDENT ID FIELD
        JLabel lblStudentId = new JLabel("Student ID:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        mainPanel.add(lblStudentId, gbc);

        txtStudentId = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        mainPanel.add(txtStudentId, gbc);

        // Add hint label
        JLabel hintId = new JLabel("(10 digits, e.g., 2201040100)");
        hintId.setFont(new Font("Arial", Font.ITALIC, 10));
        hintId.setForeground(Color.GRAY);
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(hintId, gbc);

        //FULL NAME FIELD
        JLabel lblFullName = new JLabel("Full Name:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        mainPanel.add(lblFullName, gbc);

        txtFullName = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        mainPanel.add(txtFullName, gbc);

        // BUTTONS PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        // Set preferred button sizes
        Dimension buttonSize = new Dimension(80, 30);
        btnSave.setPreferredSize(buttonSize);
        btnCancel.setPreferredSize(buttonSize);

        // Add action listeners
        btnSave.addActionListener(e -> saveStudent());
        btnCancel.addActionListener(e -> dispose()); // Close dialog

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        //ASSEMBLE DIALOG
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void saveStudent() {
        String studentId = txtStudentId.getText().trim();
        String fullName = txtFullName.getText().trim();

        //VALIDATION
        if (studentId.isEmpty() || fullName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (studentId.length() != 10) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must be exactly 10 digits!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtStudentId.requestFocus();
            return;
        }
        if (!studentId.matches("\\d+")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must contain only numbers!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtStudentId.requestFocus();
            return;
        }
        if (dbManager.studentExists(studentId)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student ID already exists!",
                    "Duplicate Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtStudentId.requestFocus();
            return;
        }

        //SAVE TO DATABASE

        Student student = new Student(studentId, fullName);
        boolean success = dbManager.addStudent(student);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add student. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
