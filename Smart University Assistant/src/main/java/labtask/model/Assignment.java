package labtask.model;

import java.io.Serializable;

public class Assignment implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String courseCode;
    private final String teacherId;

    private final String title;
    private final String dueDate;

    public Assignment(String courseCode, String teacherId, String title, String dueDate) {
        this.courseCode = courseCode;
        this.teacherId = teacherId;
        this.title = title;
        this.dueDate = dueDate;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String newDueDate) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setTitle(String newTitle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
