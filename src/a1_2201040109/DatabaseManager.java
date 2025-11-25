package a1_2201040109;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:src/a1_2201040109/student_course.db";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    //Student operation

    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (student_id, full_name) VALUES (?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getFullName());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id";
        try (Connection con = getConnection();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getString("student_id"),
                        rs.getString("full_name")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving students: " + e.getMessage());
        }

        return students;
    }

    public boolean deleteStudent(String studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    public boolean studentExists(String studentId) {
        String sql = "SELECT COUNT(*) FROM students WHERE student_id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("Error checking student existence: " + e.getMessage());
        }

        return false;
    }

    //Course operation
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO courses (module_code, course_name) VALUES (?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, course.getModuleCode());
            ps.setString(2, course.getCourseName());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error adding course: " + e.getMessage());
            return false;
        }
    }

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses ORDER BY module_code";

        try (Connection con = getConnection();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                Course course = new Course(
                        rs.getString("module_code"),
                        rs.getString("course_name")
                );
                courses.add(course);
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving courses: " + e.getMessage());
        }

        return courses;
    }

    public boolean deleteCourse(String moduleCode) {
        String sql = "DELETE FROM courses WHERE module_code = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, moduleCode);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting course: " + e.getMessage());
            return false;
        }
    }

    public boolean courseExists(String moduleCode) {
        String sql = "SELECT COUNT(*) FROM courses WHERE module_code = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, moduleCode);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("Error checking course existence: " + e.getMessage());
        }

        return false;
    }

    //Score operation

    public boolean addScore(Score score) {
        String sql = "INSERT INTO scores (student_id, module_code, score) VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, score.getStudentId());
            ps.setString(2, score.getModuleCode());
            ps.setDouble(3, score.getScore());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error adding score: " + e.getMessage());
            return false;
        }
    }

    public List<Score> getAllScores() {
        List<Score> scores = new ArrayList<>();
        String sql = "SELECT s.id, s.student_id, s.module_code, s.score, " +
                "st.full_name, c.course_name " +
                "FROM scores s " +
                "JOIN students st ON s.student_id = st.student_id " +
                "JOIN courses c ON s.module_code = c.module_code " +
                "ORDER BY s.id";

        try (Connection con = getConnection();
             Statement s = con.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                Score score = new Score(
                        rs.getInt("id"),
                        rs.getString("student_id"),
                        rs.getString("module_code"),
                        rs.getDouble("score")
                );
                score.setStudentName(rs.getString("full_name"));
                score.setCourseName(rs.getString("course_name"));
                scores.add(score);
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving scores: " + e.getMessage());
        }

        return scores;
    }

    public boolean deleteScore(int scoreId) {
        String sql = "DELETE FROM scores WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, scoreId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting score: " + e.getMessage());
            return false;
        }
    }
}
