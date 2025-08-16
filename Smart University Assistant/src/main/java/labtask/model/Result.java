package labtask.model;

import java.io.Serializable;

public class Result implements Serializable {
    private String courseCode;
    private String teacherId;
    private String studentId;
    private String marks;
    private String grade;

    public Result(String courseCode, String teacherId, String studentId, String marks, String grade) {
        this.courseCode = courseCode;
        this.teacherId = teacherId;
        this.studentId = studentId;
        this.marks = marks;
        this.grade = grade;
    }

    // Getters and setters
    public String getCourseCode() {
        return courseCode;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setMarks(String marks) {
        this.marks = marks;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}