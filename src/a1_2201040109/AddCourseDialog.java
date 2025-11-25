package a1_2201040109;

import javax.swing.*;
import java.awt.*;

public class AddCourseDialog extends JDialog {

    private DatabaseManager dbManager;
    private JTextField txtModuleCode;
    private JTextField txtCourseName;
    private JButton btnSave;
    private JButton btnCancel;

    public AddCourseDialog(JFrame parent, DatabaseManager dbManager) {
        super(parent, "Add Course", true);
        this.dbManager = dbManager;
        initializeUI();
    }

    private void initializeUI() {
        setSize(400, 200);
        setLocationRelativeTo(getParent()); // Center relative to parent window
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //MODULE CODE FIELD
        JLabel lblModuleCode = new JLabel("Module Code:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        mainPanel.add(lblModuleCode, gbc);

        txtModuleCode = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        mainPanel.add(txtModuleCode, gbc);

        // Add hint label
        JLabel hintCode = new JLabel("(9 characters, e.g., 61FIT3JSD)");
        hintCode.setFont(new Font("Arial", Font.ITALIC, 10));
        hintCode.setForeground(Color.GRAY);
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(hintCode, gbc);

        // COURSE NAME FIELD
        JLabel lblCourseName = new JLabel("Course Name:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        mainPanel.add(lblCourseName, gbc);

        txtCourseName = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        mainPanel.add(txtCourseName, gbc);

        //BUTTONS PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        Dimension buttonSize = new Dimension(80, 30);
        btnSave.setPreferredSize(buttonSize);
        btnCancel.setPreferredSize(buttonSize);

        btnSave.addActionListener(e -> saveCourse());
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        // ASSEMBLE DIALOG
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void saveCourse() {
        String moduleCode = txtModuleCode.getText().trim();
        String courseName = txtCourseName.getText().trim();

        //VALIDATION
        if (moduleCode.isEmpty() || courseName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (moduleCode.length() != 9) {
            JOptionPane.showMessageDialog(
                    this,
                    "Module Code must be exactly 9 characters!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtModuleCode.requestFocus();
            return;
        }
        if (dbManager.courseExists(moduleCode)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Module Code already exists!",
                    "Duplicate Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtModuleCode.requestFocus();
            return;
        }

        //SAVE TO DATABASE

        Course course = new Course(moduleCode, courseName);
        boolean success = dbManager.addCourse(course);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Course added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add course. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
