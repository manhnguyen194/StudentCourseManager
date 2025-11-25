package a1_2201040109;

public class Course {
    private String moduleCode;
    private String courseName;

    public Course(String moduleCode, String courseName) {
        this.moduleCode = moduleCode;
        this.courseName = courseName;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Course[" +
                "moduleCode='" + moduleCode + '\'' +
                ", courseName='" + courseName + '\'' +
                ']';
    }
}
