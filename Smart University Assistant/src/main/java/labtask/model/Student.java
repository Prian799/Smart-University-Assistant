package labtask.model;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String name;
    private final String batch;
    private final String department;

    private final String phone;
    private final String password;

    public Student(String id, String name, String batch, String department, String phone, String password) {
        this.id = id;
        this.name = name;
        this.batch = batch;
        this.department = department;
        this.phone = phone;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBatch() {
        return batch;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }
}
