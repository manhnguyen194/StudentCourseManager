package a1_2201040109;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Main window for showing Students, Courses and Scores.
 */
public class MainWindow extends JFrame{
    private DatabaseManager dbManager;

    private JTable table;
    private DefaultTableModel model;
    private JRadioButton rbStudents, rbCourses, rbScores;
    private ButtonGroup buttonGroup;
    private JButton btnAddStudent, btnAddCourse, btnAddScore;

    // used to decide which dataset is currently shown
    private String activeView = "Students";

    public MainWindow() {
        dbManager = new DatabaseManager();
        setupGUI();
        loadStudentsData();
    }

    private void setupGUI() {
        setTitle("F2025 JSD Assignment");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //TOP PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));

        rbStudents = new JRadioButton("Students", true);
        rbCourses = new JRadioButton("Courses");
        rbScores = new JRadioButton("Scores");

        //only one can be selected in group
        buttonGroup = new ButtonGroup();
        buttonGroup.add(rbStudents);
        buttonGroup.add(rbCourses);
        buttonGroup.add(rbScores);
        //add action listener
        rbStudents.addActionListener(e -> switchView("Students"));
        rbCourses.addActionListener(e -> switchView("Courses"));
        rbScores.addActionListener(e -> switchView("Scores"));

        topPanel.add(rbStudents);
        topPanel.add(rbCourses);
        topPanel.add(rbScores);

        //CENTER PANEL
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == getColumnCount() - 1;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        enableCellTooltips();

        //add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        //RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        btnAddStudent = new JButton("Add Student");
        btnAddCourse = new JButton("Add Course");
        btnAddScore = new JButton("Add Score");

        //button sizes
        Dimension buttonSize = new Dimension(150, 35);
        btnAddStudent.setMaximumSize(buttonSize);
        btnAddCourse.setMaximumSize(buttonSize);
        btnAddScore.setMaximumSize(buttonSize);

        //make buttons same width
        btnAddStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddScore.setAlignmentX(Component.CENTER_ALIGNMENT);

        //add action listeners
        btnAddStudent.addActionListener(e -> openAddStudentDialog());
        btnAddCourse.addActionListener(e -> openAddCourseDialog());
        btnAddScore.addActionListener(e -> openAddScoreDialog());

        // Add buttons to panel with spacing
        rightPanel.add(Box.createVerticalStrut(20)); // Top spacing
        rightPanel.add(btnAddStudent);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(btnAddCourse);
        rightPanel.add(Box.createVerticalStrut(15));
        rightPanel.add(btnAddScore);
        rightPanel.add(Box.createVerticalGlue()); // Push buttons to top

        //ASSEMBLE PANELS
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        add(mainPanel);
    }
    //Switch view
    private void switchView(String view) {
        activeView = view;

        switch (view) {
            case "Students": loadStudentsData();break;
            case "Courses": loadCoursesData();break;
            case "Scores": loadScoresData();break;
        }
    }

    //Data loading
    private void loadStudentsData() {
        //Clear existing data
        model.setRowCount(0);
        model.setColumnCount(0);

        //Set column headers
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Action");

        //Get data from database
        List<Student> students = dbManager.getAllStudents();

        for (Student student : students) {
            Object[] row = {
                    student.getStudentId(),
                    student.getFullName(),
                    "Delete"
            };
            model.addRow(row);
        }

        addDeleteButtonColumn(2);
        autoResizeColumns();
    }

    private void loadCoursesData() {
        //Clear existing data
        model.setRowCount(0);
        model.setColumnCount(0);

        //Set column headers
        model.addColumn("Module Code");
        model.addColumn("Course Name");
        model.addColumn("Action");

        //Get data from database
        List<Course> courses = dbManager.getAllCourses();

        for (Course course : courses) {
            Object[] row = {
                    course.getModuleCode(),
                    course.getCourseName(),
                    "Delete"
            };
            model.addRow(row);
        }

        addDeleteButtonColumn(2);
        autoResizeColumns();
    }

    private void loadScoresData() {
        //Clear existing data
        model.setRowCount(0);
        model.setColumnCount(0);

        //Set column headers
        model.addColumn("ID");
        model.addColumn("Student ID");
        model.addColumn("Student Name");
        model.addColumn("Module Code");
        model.addColumn("Course Name");
        model.addColumn("Score");
        model.addColumn("Action");

        //Get data from database
        List<Score> scores = dbManager.getAllScores();

        for (Score score : scores) {
            Object[] row = {
                    score.getId(),
                    score.getStudentId(),
                    score.getStudentName(),
                    score.getModuleCode(),
                    score.getCourseName(),
                    score.getScore(),
                    "Delete"
            };
            model.addRow(row);
        }

        addDeleteButtonColumn(6);
        autoResizeColumns();
    }

    //delete button
    private void addDeleteButtonColumn(int col) {
        table.getColumnModel().getColumn(col).setCellRenderer(
                new ButtonRenderer()
        );
        table.getColumnModel().getColumn(col).setCellEditor(
                new ButtonEditor(new JCheckBox(), this)
        );

        table.getColumnModel().getColumn(col).setMaxWidth(100);
        table.getColumnModel().getColumn(col).setMinWidth(100);
    }

    public void handleDelete(int row) {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this record?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean ok = false;

        if (activeView.equals("Students")) {
            String id = (String) model.getValueAt(row, 0);
            ok = dbManager.deleteStudent(id);

        } else if (activeView.equals("Courses")) {
            String code = (String) model.getValueAt(row, 0);
            ok = dbManager.deleteCourse(code);

        } else if (activeView.equals("Scores")) {
            int id = (int) model.getValueAt(row, 0);
            ok = dbManager.deleteScore(id);
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Record deleted.");
            switchView(activeView);
        } else {
            JOptionPane.showMessageDialog(this, "Delete failed.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Dialog opeing method
    private void openAddStudentDialog() {
        AddStudentDialog dialog = new AddStudentDialog(this, dbManager);
        dialog.setVisible(true);

        // Refresh students view if its currently displayed
        if (activeView.equals("Students")) {
            loadStudentsData();
        }
    }

    private void openAddCourseDialog() {
        AddCourseDialog dialog = new AddCourseDialog(this, dbManager);
        dialog.setVisible(true);

        // Refresh courses view if its currently displayed
        if (activeView.equals("Courses")) {
            loadCoursesData();
        }
    }

    private void openAddScoreDialog() {
        AddScoreDialog dialog = new AddScoreDialog(this, dbManager);
        dialog.setVisible(true);

        // Refresh scores view if its currently displayed
        if (activeView.equals("Scores")) {
            loadScoresData();
        }
    }

    //BUTTON RENDERER CLASS

    class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "Delete" : value.toString());
            return this;
        }
    }

    //BUTTON EDITOR CLASS

    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        private int clickedRow;
        private MainWindow parentWindow;

        public ButtonEditor(JCheckBox checkBox, MainWindow parent) {
            super(checkBox);
            this.parentWindow = parent;
            button = new JButton();
            button.setOpaque(true);

            // Add action listener to the button
            button.addActionListener(e -> {
                fireEditingStopped();
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            label = (value == null) ? "Delete" : value.toString();
            button.setText(label);
            isPushed = true;
            clickedRow = row;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                // Perform delete action
                parentWindow.handleDelete(clickedRow);
            }
            isPushed = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }
    }

    private void enableCellTooltips() {
        // Override JTable's getToolTipText method
        table = new JTable(model) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only the last column (Action column) should be editable
                return column == getColumnCount() - 1;
            }

            @Override
            public String getToolTipText(java.awt.event.MouseEvent e) {
                String tip = null;
                java.awt.Point p = e.getPoint();
                int rowIndex = rowAtPoint(p);
                int colIndex = columnAtPoint(p);

                try {
                    // Don't show tooltip for Delete button
                    if (colIndex == getColumnCount() - 1) {
                        return null;
                    }

                    // Get the value and show it as tooltip
                    Object value = getValueAt(rowIndex, colIndex);
                    if (value != null) {
                        tip = value.toString();
                    }
                } catch (RuntimeException e1) {
                    // Catch any exceptions
                }

                return tip;
            }
        };

        ToolTipManager.sharedInstance().setInitialDelay(100);
    }
    private void autoResizeColumns() {
        for (int column = 0; column < table.getColumnCount(); column++) {
            int maxWidth = 50; // Minimum width

            // Check header width
            javax.swing.table.TableColumn tableColumn = table.getColumnModel().getColumn(column);
            javax.swing.table.TableCellRenderer headerRenderer = table.getTableHeader().getDefaultRenderer();
            Component headerComp = headerRenderer.getTableCellRendererComponent(
                    table, tableColumn.getHeaderValue(), false, false, 0, column);
            maxWidth = Math.max(maxWidth, headerComp.getPreferredSize().width);

            // Check cell widths
            for (int row = 0; row < table.getRowCount(); row++) {
                javax.swing.table.TableCellRenderer cellRenderer = table.getCellRenderer(row, column);
                Component comp = table.prepareRenderer(cellRenderer, row, column);
                maxWidth = Math.max(comp.getPreferredSize().width + 10, maxWidth);
            }

            // Don't make action column too wide
            if (column == table.getColumnCount() - 1) {
                maxWidth = 100; // Fixed width for Delete button column
            }

            tableColumn.setPreferredWidth(maxWidth);
        }
    }
}
