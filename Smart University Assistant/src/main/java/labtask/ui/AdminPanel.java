package labtask.ui;

import labtask.model.Student;
import labtask.model.Teacher;
import labtask.model.Course;
import util.FileHandler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.EmptyBorder;

public class AdminPanel extends JFrame {
    private boolean darkTheme = false;
    private final CardLayout contentCardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(contentCardLayout);
    private final String[] menuItems = { "Students", "Teachers", "Courses", "Routine", "Notice" };
    private final JPanel[] menuItemPanels = new JPanel[menuItems.length];

    private int activeMenuIndex = 0;

    // Tables and models
    private JTable studentTable;
    private DefaultTableModel studentTableModel;
    private JTable teacherTable;
    private DefaultTableModel teacherTableModel;
    private JTable courseTable;
    private DefaultTableModel courseTableModel;

    // File handlers
    private FileHandler<Student> studentFile = new FileHandler<>("students.dat");
    private FileHandler<Teacher> teacherFile = new FileHandler<>("teachers.dat");
    private FileHandler<Course> courseFile = new FileHandler<>("courses.dat");
    private FileHandler<String[]> routineFile = new FileHandler<>("routine.dat");
    private FileHandler<String> noticeFile = new FileHandler<>("notice.dat");


    public AdminPanel() {
        setTitle("Admin Panel - Sylhet Metropolitan University");
        setMinimumSize(new Dimension(1200, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
        applyTheme();
    }

    private void initComponents() {
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Sidebar
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setLayout(new BorderLayout());
        sidebarPanel.setBackground(new Color(52, 73, 94));

        // Sidebar header with logo and title
        JPanel sidebarHeader = new JPanel();
        sidebarHeader.setLayout(new BoxLayout(sidebarHeader, BoxLayout.Y_AXIS));
        sidebarHeader.setBackground(new Color(52, 73, 94));
        sidebarHeader.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel titleLabel = new JLabel("Metropolitan University");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Admin Panel");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        subtitleLabel.setAlignmentX(CENTER_ALIGNMENT);

        sidebarHeader.add(titleLabel);
        sidebarHeader.add(Box.createVerticalStrut(5));
        sidebarHeader.add(subtitleLabel);

        // Sidebar menu
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(52, 73, 94));
        menuPanel.setBorder(BorderFactory.createEmptyBorder());

        // Create menu items
        for (int i = 0; i < menuItems.length; i++) {
            final int index = i;
            menuItemPanels[i] = createMenuItem(menuItems[i], i == activeMenuIndex);

            menuItemPanels[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    setActiveMenu(index);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (index != activeMenuIndex) {
                        menuItemPanels[index].setBackground(new Color(52, 73, 94));
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (index != activeMenuIndex) {
                        menuItemPanels[index].setBackground(new Color(52, 73, 94));
                    }
                }
            });

            menuPanel.add(menuItemPanels[i]);
        }

        // Sidebar footer with logout button
        JPanel sidebarFooter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        sidebarFooter.setBackground(new Color(52, 73, 94));
        sidebarFooter.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setPreferredSize(new Dimension(200, 40));
        logoutButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        logoutButton.addActionListener(e -> {
            new MainFrame();
            dispose();
        });

        sidebarFooter.add(logoutButton);

        // Add components to sidebar
        sidebarPanel.add(sidebarHeader, BorderLayout.NORTH);
        sidebarPanel.add(menuPanel, BorderLayout.CENTER);
        sidebarPanel.add(sidebarFooter, BorderLayout.SOUTH);

        // Content panel
        contentPanel.setBackground(Color.WHITE);

        // Create content for each menu item
        contentPanel.add(createStudentsPanel(), "Students");
        contentPanel.add(createTeachersPanel(), "Teachers");
        contentPanel.add(createCoursesPanel(), "Courses");
        contentPanel.add(createRoutinePanel(), "Routine");
        contentPanel.add(createNoticePanel(), "Notice");


        // Add components to main panel
        mainPanel.add(sidebarPanel, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createMenuItem(String text, boolean isActive) {
        JPanel menuItem = new JPanel(new BorderLayout());
        menuItem.setBackground(isActive ? new Color(44, 62, 80) : new Color(52, 73, 94));
        menuItem.setBorder(new EmptyBorder(12, 15, 12, 15));
        menuItem.setMaximumSize(new Dimension(250, 50));

        JLabel iconLabel = new JLabel("•"); // Placeholder for icon
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel textLabel = new JLabel(text);
        textLabel.setForeground(Color.WHITE);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        menuItem.add(iconLabel, BorderLayout.WEST);
        menuItem.add(textLabel, BorderLayout.CENTER);

        return menuItem;
    }

    private void setActiveMenu(int index) {
        if (index != activeMenuIndex) {
            // Update menu item appearance
            menuItemPanels[activeMenuIndex].setBackground(new Color(52, 73, 94));
            menuItemPanels[index].setBackground(new Color(44, 62, 80));

            // Update active menu index
            activeMenuIndex = index;

            // Show the corresponding content
            contentCardLayout.show(contentPanel, menuItems[index]);
        }
    }

    private JPanel createStudentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Student Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addStudentBtn = createStyledButton("Add Student", new Color(70, 130, 180));
        JButton removeStudentBtn = createStyledButton("Remove Selected", new Color(200, 70, 70));

        buttonsPanel.add(addStudentBtn);
        buttonsPanel.add(removeStudentBtn);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Student table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        studentTableModel = new DefaultTableModel(new String[] { "Student ID", "Name", "Batch", "Department", "Phone" },
                0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(studentTableModel);
        styleTable(studentTable);

        JScrollPane studentScroll = new JScrollPane(studentTable);
        studentScroll.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(studentScroll, BorderLayout.CENTER);

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        // Load initial data
        loadStudents();

        // Add action listeners
        addStudentBtn.addActionListener(e -> addStudent());
        removeStudentBtn.addActionListener(e -> removeStudent());

        return panel;
    }

    private JPanel createTeachersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Teacher Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addTeacherBtn = createStyledButton("Add Teacher", new Color(100, 130, 180));
        JButton removeTeacherBtn = createStyledButton("Remove Selected", new Color(200, 70, 70));
        JButton assignTeacherBtn = createStyledButton("Assign to Course", new Color(50, 150, 100));

        buttonsPanel.add(addTeacherBtn);
        buttonsPanel.add(removeTeacherBtn);
        buttonsPanel.add(assignTeacherBtn);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Teacher table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        teacherTableModel = new DefaultTableModel(new String[] { "Teacher ID", "Name", "Phone" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        teacherTable = new JTable(teacherTableModel);
        styleTable(teacherTable);

        JScrollPane teacherScroll = new JScrollPane(teacherTable);
        teacherScroll.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(teacherScroll, BorderLayout.CENTER);

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        // Load initial data
        loadTeachers();

        // Add action listeners
        addTeacherBtn.addActionListener(e -> addTeacher());
        removeTeacherBtn.addActionListener(e -> removeTeacher());
        assignTeacherBtn.addActionListener(e -> assignTeacherToCourse());

        return panel;
    }

    private JPanel createCoursesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Course Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addCourseBtn = createStyledButton("Add Course", new Color(70, 130, 180));
        JButton removeCourseBtn = createStyledButton("Remove Selected", new Color(200, 70, 70));

        buttonsPanel.add(addCourseBtn);
        buttonsPanel.add(removeCourseBtn);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Course table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        courseTableModel = new DefaultTableModel(new String[] { "Course Code", "Course Name", "Assigned Teacher" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        courseTable = new JTable(courseTableModel);
        styleTable(courseTable);

        JScrollPane courseScroll = new JScrollPane(courseTable);
        courseScroll.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(courseScroll, BorderLayout.CENTER);

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        // Load initial data
        loadCourses();

        // Add action listeners
        addCourseBtn.addActionListener(e -> addCourse());
        removeCourseBtn.addActionListener(e -> removeCourse());

        return panel;
    }

    // routine
    private JPanel createRoutinePanel() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Color.WHITE);
    panel.setBorder(new EmptyBorder(20, 20, 20, 20));

    JLabel headerLabel = new JLabel("Routine Management");
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    headerLabel.setForeground(Color.BLACK);

    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setOpaque(false);
    headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));
    headerPanel.add(headerLabel, BorderLayout.WEST);

    // Buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
    buttonPanel.setOpaque(false);

    JButton addRoutineBtn = createStyledButton("Add Routine Row", new Color(70, 130, 180));
    JButton removeRoutineBtn = createStyledButton("Remove Selected", new Color(200, 70, 70));
    JButton saveRoutineBtn = createStyledButton("Save Routine", new Color(50, 150, 100));

    buttonPanel.add(addRoutineBtn);
    buttonPanel.add(removeRoutineBtn);
    buttonPanel.add(saveRoutineBtn);

    headerPanel.add(buttonPanel, BorderLayout.EAST);

    // Table
    DefaultTableModel routineTableModel = new DefaultTableModel(
            new String[] { "Day", "Time", "Course", "Teacher" }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return true;
        }
    };
    JTable routineTable = new JTable(routineTableModel);
    styleTable(routineTable);

    // Load existing routine
    List<String[]> routines = routineFile.loadList();
    if (routines != null) {
        for (String[] row : routines) {
            routineTableModel.addRow(row);
        }
    }

    JScrollPane scrollPane = new JScrollPane(routineTable);
    scrollPane.setBorder(BorderFactory.createEmptyBorder());

    // Button actions
    addRoutineBtn.addActionListener(e -> routineTableModel.addRow(new Object[] { "", "", "", "" }));

    removeRoutineBtn.addActionListener(e -> {
        int selectedRow = routineTable.getSelectedRow();
        if (selectedRow != -1) {
            routineTableModel.removeRow(selectedRow);
        } else {
            showError("Select a row to remove.");
        }
    });

    saveRoutineBtn.addActionListener(e -> {
        try {
            List<String[]> updated = new ArrayList<>();
            for (int i = 0; i < routineTableModel.getRowCount(); i++) {
                String[] row = new String[4];
                for (int j = 0; j < 4; j++) {
                    row[j] = String.valueOf(routineTableModel.getValueAt(i, j)).trim();
                }
                updated.add(row);
            }
            routineFile.saveList(updated);
            showSuccess("Routine saved successfully!");
        } catch (IOException ex) {
            showError("Failed to save routine: " + ex.getMessage());
        }
    });

    panel.add(headerPanel, BorderLayout.NORTH);
    panel.add(scrollPane, BorderLayout.CENTER);

    return panel;
}


// notice
private JPanel createNoticePanel() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(Color.WHITE);
    panel.setBorder(new EmptyBorder(20, 20, 20, 20));

    JLabel headerLabel = new JLabel("Notice Board");
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    headerLabel.setForeground(Color.BLACK);

    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setOpaque(false);
    headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));
    headerPanel.add(headerLabel, BorderLayout.WEST);

    // Buttons
    JButton saveNoticeBtn = createStyledButton("Save Notice", new Color(50, 150, 100));
    headerPanel.add(saveNoticeBtn, BorderLayout.EAST);

    // Text area
    JTextArea noticeArea = new JTextArea();
    noticeArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
    noticeArea.setLineWrap(true);
    noticeArea.setWrapStyleWord(true);

    // Load existing notice
    List<String> notices = noticeFile.loadList();
    if (notices != null && !notices.isEmpty()) {
        noticeArea.setText(notices.get(0));
    }

    JScrollPane scrollPane = new JScrollPane(noticeArea);
    scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

    saveNoticeBtn.addActionListener(e -> {
        try {
            List<String> toSave = new ArrayList<>();
            toSave.add(noticeArea.getText().trim());
            noticeFile.saveList(toSave);
            showSuccess("Notice saved successfully!");
        } catch (IOException ex) {
            showError("Failed to save notice: " + ex.getMessage());
        }
    });

    panel.add(headerPanel, BorderLayout.NORTH);
    panel.add(scrollPane, BorderLayout.CENTER);

    return panel;
}


    // Student operations
    private void addStudent() {
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField batchField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField phoneField = new JTextField();

        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Batch:"));
        inputPanel.add(batchField);
        inputPanel.add(new JLabel("Department:"));
        inputPanel.add(deptField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel,
                "Add New Student", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String batch = batchField.getText().trim();
            String dept = deptField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || batch.isEmpty() || dept.isEmpty() || phone.isEmpty()) {
                showError("All fields are required!");
                return;
            }

            try {
                List<Student> students = studentFile.loadList();
                if (students == null)
                    students = new ArrayList<>();

                if (students.stream().anyMatch(s -> s.getId().equals(id))) {
                    showError("Student ID already exists!");
                    return;
                }

                Student student = new Student(id, name, batch, dept, phone, "defaultpass");
                students.add(student);
                studentFile.saveList(students);
                loadStudents();
                showSuccess("Student added successfully!");
            } catch (IOException ex) {
                showError("Failed to save student data: " + ex.getMessage());
            }
        }
    }

    private void removeStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            showError("Select a student to remove.");
            return;
        }

        try {
            String studentId = (String) studentTableModel.getValueAt(selectedRow, 0);
            List<Student> students = studentFile.loadList();
            if (students == null)
                students = new ArrayList<>();

            students.removeIf(s -> s.getId().equals(studentId));
            studentFile.saveList(students);

            loadStudents();
            showSuccess("Student removed successfully!");
        } catch (IOException ex) {
            showError("Failed to update data: " + ex.getMessage());
        }
    }

    private void loadStudents() {
        studentTableModel.setRowCount(0);
        List<Student> students = studentFile.loadList();
        if (students != null) {
            students.forEach(s -> studentTableModel.addRow(new Object[] {
                    s.getId(),
                    s.getName(),
                    s.getBatch(),
                    s.getDepartment(),
                    s.getPhone()
            }));
        }
    }

    private void addTeacher() {
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        inputPanel.add(new JLabel("Teacher ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);

        int result = JOptionPane.showConfirmDialog(this, inputPanel,
                "Add New Teacher", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty()) {
                showError("All fields are required!");
                return;
            }

            try {
                List<Teacher> teachers = teacherFile.loadList();
                if (teachers == null)
                    teachers = new ArrayList<>();

                if (teachers.stream().anyMatch(t -> t.getId().equals(id))) {
                    showError("Teacher ID already exists!");
                    return;
                }

                Teacher teacher = new Teacher(id, name, phone, "defaultpass");
                teachers.add(teacher);
                teacherFile.saveList(teachers);
                loadTeachers();
                showSuccess("Teacher added successfully!");
            } catch (IOException ex) {
                showError("Failed to save teacher data: " + ex.getMessage());
            }
        }
    }

    private void removeTeacher() {
        int selectedRow = teacherTable.getSelectedRow();
        if (selectedRow == -1) {
            showError("Select a teacher to remove.");
            return;
        }

        try {
            String teacherId = (String) teacherTableModel.getValueAt(selectedRow, 0);
            List<Teacher> teachers = teacherFile.loadList();
            if (teachers == null)
                teachers = new ArrayList<>();

            teachers.removeIf(t -> t.getId().equals(teacherId));
            teacherFile.saveList(teachers);

            // Update courses that might have this teacher assigned
            List<Course> courses = courseFile.loadList();
            if (courses != null) {
                for (Course c : courses) {
                    if (teacherId.equals(c.getAssignedTeacherId())) {
                        c.setAssignedTeacherId(null);
                    }
                }
                courseFile.saveList(courses);
            }

            loadTeachers();
            loadCourses();
            showSuccess("Teacher removed successfully!");
        } catch (IOException ex) {
            showError("Failed to update data: " + ex.getMessage());
        }
    }

    private void assignTeacherToCourse() {
        try {
            int tRow = teacherTable.getSelectedRow();
            int cRow = courseTable.getSelectedRow();

            if (tRow == -1 || cRow == -1) {
                showError("Select both a teacher and a course.");
                return;
            }

            String teacherId = (String) teacherTableModel.getValueAt(tRow, 1);
            String courseCode = (String) courseTableModel.getValueAt(cRow, 0);

            List<Course> courses = courseFile.loadList();
            if (courses == null)
                courses = new ArrayList<>();

            for (Course c : courses) {
                if (c.getCourseCode().equals(courseCode)) {
                    c.setAssignedTeacherId(teacherId);
                    break;
                }
            }

            courseFile.saveList(courses);
            loadCourses();
            showSuccess("Teacher assigned to course.");
        } catch (IOException ex) {
            showError("Failed to assign teacher: " + ex.getMessage());
        }
    }

    // Course operations (existing methods)
    private void addCourse() {
        try {
            String code = JOptionPane.showInputDialog(this, "Enter Course Code:");
            String name = JOptionPane.showInputDialog(this, "Enter Course Name:");

            if (code == null || name == null || code.trim().isEmpty() || name.trim().isEmpty()) {
                showError("Invalid input!");
                return;
            }

            List<Course> courses = courseFile.loadList();
            if (courses == null)
                courses = new ArrayList<>();

            if (courses.stream().anyMatch(c -> c.getCourseCode().equals(code.trim()))) {
                showError("Course code already exists!");
                return;
            }

            courses.add(new Course(code.trim(), name.trim()));
            courseFile.saveList(courses);
            loadCourses();
            showSuccess("Course added successfully!");
        } catch (IOException ex) {
            showError("Failed to add course: " + ex.getMessage());
        }
    }

    private void removeCourse() {
        try {
            int selectedRow = courseTable.getSelectedRow();
            if (selectedRow == -1) {
                showError("Select a course to remove.");
                return;
            }

            String courseCode = (String) courseTableModel.getValueAt(selectedRow, 0);
            List<Course> courses = courseFile.loadList();

            if (courses != null) {
                courses.removeIf(c -> c.getCourseCode().equals(courseCode));
                courseFile.saveList(courses);
                loadCourses();
                showSuccess("Course removed successfully!");
            }
        } catch (IOException ex) {
            showError("Failed to remove course: " + ex.getMessage());
        }
    }

    private void loadTeachers() {
        teacherTableModel.setRowCount(0);
        List<Teacher> teachers = teacherFile.loadList();
        if (teachers != null) {
            teachers.forEach(t -> teacherTableModel.addRow(new Object[] { t.getId(), t.getName(), t.getPhone() }));
        }
    }

    private void loadCourses() {
        courseTableModel.setRowCount(0);
        List<Course> courses = courseFile.loadList();
        if (courses != null) {
            courses.forEach(c -> courseTableModel.addRow(new Object[] {
                    c.getCourseCode(),
                    c.getCourseName(),
                    c.getAssignedTeacherId() != null ? c.getAssignedTeacherId() : "Not Assigned"
            }));
        }
    }

    // Helper methods
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        button.setPreferredSize(new Dimension(180, 35));
        return button;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(230, 230, 230));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(240, 240, 240));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setSelectionBackground(new Color(232, 242, 254));
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void applyTheme() {
        // Theme application logic can be added here if needed
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminPanel());
    }
}