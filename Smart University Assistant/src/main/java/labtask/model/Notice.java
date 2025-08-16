package labtask.model;

import java.io.Serializable;

public class Notice implements Serializable {
    private String teacherId;
    private String title;
    private String content;

    public Notice(String teacherId, String title, String content) {
        this.teacherId = teacherId;
        this.title = title;
        this.content = content;
    }

    // Properly implement getTeacherId()
    public String getTeacherId() {
        return this.teacherId;
    }

    // Getters and setters for other fields
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}