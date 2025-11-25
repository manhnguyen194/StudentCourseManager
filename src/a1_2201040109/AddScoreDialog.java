package a1_2201040109;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddScoreDialog extends JDialog {

    private DatabaseManager dbManager;
    private JComboBox<String> cmbStudentId;
    private JComboBox<String> cmbModuleCode;
    private JTextField txtScore;
    private JButton btnSave;
    private JButton btnCancel;

    public AddScoreDialog(JFrame parent, DatabaseManager dbManager) {
        super(parent, "Add Score", true);
        this.dbManager = dbManager;
        initializeUI();
        loadComboBoxData();
    }

    private void initializeUI() {
        setSize(400, 250);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //STUDENT ID DROPDOWN
        JLabel lblStudentId = new JLabel("Student ID:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        mainPanel.add(lblStudentId, gbc);

        cmbStudentId = new JComboBox<>();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        mainPanel.add(cmbStudentId, gbc);

        //MODULE CODE DROPDOWN
        JLabel lblModuleCode = new JLabel("Module Code:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        mainPanel.add(lblModuleCode, gbc);

        cmbModuleCode = new JComboBox<>();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        mainPanel.add(cmbModuleCode, gbc);

        //SCORE FIELD
        JLabel lblScore = new JLabel("Score:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        mainPanel.add(lblScore, gbc);

        txtScore = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        mainPanel.add(txtScore, gbc);

        JLabel hintScore = new JLabel("(Real number between 0 and 10)");
        hintScore.setFont(new Font("Arial", Font.ITALIC, 10));
        hintScore.setForeground(Color.GRAY);
        gbc.gridx = 1;
        gbc.gridy = 3;
        mainPanel.add(hintScore, gbc);

        // BUTTONS PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        Dimension buttonSize = new Dimension(80, 30);
        btnSave.setPreferredSize(buttonSize);
        btnCancel.setPreferredSize(buttonSize);

        btnSave.addActionListener(e -> saveScore());
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        // ASSEMBLE DIALOG
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadComboBoxData() {
        // Load students
        List<Student> students = dbManager.getAllStudents();
        cmbStudentId.removeAllItems(); // Clear existing items

        if (students.isEmpty()) {
            cmbStudentId.addItem("No students available");
        } else {
            for (Student student : students) {
                // Display: "StudentID - Name"
                String displayText = student.getStudentId() + " - " + student.getFullName();
                cmbStudentId.addItem(displayText);
            }
        }

        // Load courses
        List<Course> courses = dbManager.getAllCourses();
        cmbModuleCode.removeAllItems(); // Clear existing items

        if (courses.isEmpty()) {
            cmbModuleCode.addItem("No courses available");
        } else {
            for (Course course : courses) {
                // Display: "ModuleCode - CourseName"
                String displayText = course.getModuleCode() + " - " + course.getCourseName();
                cmbModuleCode.addItem(displayText);
            }
        }
    }

    private void saveScore() {
        String studentSelection = (String) cmbStudentId.getSelectedItem();
        String courseSelection = (String) cmbModuleCode.getSelectedItem();
        String scoreText = txtScore.getText().trim();

        //VALIDATION

        if (studentSelection == null || studentSelection.equals("No students available")) {
            JOptionPane.showMessageDialog(
                    this,
                    "No students available. Please add students first.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (courseSelection == null || courseSelection.equals("No courses available")) {
            JOptionPane.showMessageDialog(
                    this,
                    "No courses available. Please add courses first.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (scoreText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Score field is required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        double scoreValue;
        try {
            scoreValue = Double.parseDouble(scoreText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Score must be a valid number!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtScore.requestFocus();
            return;
        }
        if (scoreValue < 0 || scoreValue > 10) {
            JOptionPane.showMessageDialog(
                    this,
                    "Score must be between 0 and 10!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            txtScore.requestFocus();
            return;
        }

        // EXTRACT IDS FROM SELECTIONS

        // Extract student ID (before the " - ")
        String studentId = studentSelection.split(" - ")[0];

        // Extract module code (before the " - ")
        String moduleCode = courseSelection.split(" - ")[0];

        //SAVE TO DATABASE

        Score score = new Score(studentId, moduleCode, scoreValue);
        boolean success = dbManager.addScore(score);

        if (success) {
            JOptionPane.showMessageDialog(
                    this,
                    "Score added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add score. Please check if this student-course combination already exists.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
