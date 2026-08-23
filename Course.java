public class Course {
    private int studentId;
    private String courseId;

    Course(int studentId, String courseId){
        this.studentId = studentId;
        this.courseId = courseId;

    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
