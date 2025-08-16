package labtask.model;

import java.io.Serializable;

public class Course implements Serializable {
    private String courseCode;
    private String courseName;
    private String assignedTeacherId;

    // Constructor with all fields
    public Course(String courseCode, String courseName, String assignedTeacherId) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.assignedTeacherId = assignedTeacherId;
    }

    // Constructor without assignedTeacherId (defaults to null)
    public Course(String courseCode, String courseName) {
        this(courseCode, courseName, null);
    }

    // Getters and setters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getAssignedTeacherId() {
        return assignedTeacherId;
    }

    public void setAssignedTeacherId(String assignedTeacherId) {
        this.assignedTeacherId = assignedTeacherId;
    }

    public void setCourseCode(String newCode) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setCourseName(String newName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}