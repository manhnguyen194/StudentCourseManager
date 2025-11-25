package a1_2201040109;

public class Score {
    private int id;
    private String studentId;
    private String moduleCode;
    private double score;

    private String studentName;
    private String courseName;

    public Score(int id, String studentId, String moduleCode, double score) {
        this.id = id;
        this.studentId = studentId;
        this.moduleCode = moduleCode;
        this.score = score;
    }

    public Score(String studentId, String moduleCode, double score) {
        this.studentId = studentId;
        this.moduleCode = moduleCode;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Score[" +
                "id=" + id +
                ", studentId='" + studentId + '\'' +
                ", moduleCode='" + moduleCode + '\'' +
                ", score=" + score +
                ']';
    }
}
