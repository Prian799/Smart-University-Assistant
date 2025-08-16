package labtask.ui;

import labtask.model.*;
import util.FileHandler;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.swing.table.TableCellRenderer;

public class TeacherPanel extends JFrame {
    private Teacher teacher;
    private boolean darkTheme = false;
    
    private final CardLayout contentCardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(contentCardLayout);
    private final String[] menuItems = { "Courses", "Assignments", "Results", "Notices", "Attendance" };
    private final JPanel[] menuItemPanels = new JPanel[menuItems.length];
    private int activeMenuIndex = 0;

    // File handlers
    private final FileHandler<Course> courseFile = new FileHandler<>("courses.dat");
    private final FileHandler<Assignment> assignmentFile = new FileHandler<>("assignments.dat");
    private final FileHandler<Notice> noticeFile = new FileHandler<>("notices.dat");
    private final FileHandler<Result> resultFile = new FileHandler<>("results.dat");
    private final FileHandler<Attendance> attendanceFile = new FileHandler<>("attendance.dat");

    public TeacherPanel(Teacher teacher) {
        this.teacher = teacher;
        setTitle("Teacher Panel - " + teacher.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 700));
        setLocationRelativeTo(null);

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

        JLabel subtitleLabel = new JLabel("Teacher Panel");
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
        contentPanel.add(createCoursesPanel(), "Courses");
        contentPanel.add(createAssignmentsPanel(), "Assignments");
        contentPanel.add(createResultsPanel(), "Results");
        contentPanel.add(createNoticesPanel(), "Notices");
        contentPanel.add(createAttendancePanel(), "Attendance");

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

    // -------------------- Courses Panel --------------------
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

        JButton addButton = createStyledButton("Add Course", new Color(70, 130, 180));
        buttonsPanel.add(addButton);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Course table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"Course Code", "Course Name", "Actions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return column == 2; }
        };

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(2).setCellRenderer((TableCellRenderer) new ButtonRenderer());
        table.getColumnModel().getColumn(2).setCellEditor(new ButtonEditor(new JCheckBox(), table, "Courses"));
        styleTable(table);

        loadCourses(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        addButton.addActionListener(e -> addCourse(model));

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    private void loadCourses(DefaultTableModel model) {
        model.setRowCount(0);
        List<Course> courses = courseFile.loadList();
        if (courses != null) {
            for (Course course : courses) {
                if (teacher.getId().equals(course.getAssignedTeacherId())) {
                    model.addRow(new Object[]{course.getCourseCode(), course.getCourseName(), "Edit/Delete"});
                }
            }
        }
    }

    private void addCourse(DefaultTableModel model) {
        JTextField codeField = new JTextField();
        JTextField nameField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Course Code:"));
        panel.add(codeField);
        panel.add(new JLabel("Course Name:"));
        panel.add(nameField);

        int ans = JOptionPane.showConfirmDialog(this, panel, "Add New Course",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ans == JOptionPane.OK_OPTION) {
            String code = codeField.getText().trim();
            String name = nameField.getText().trim();

            if (!code.isEmpty() && !name.isEmpty()) {
                Course newCourse = new Course(code, name, teacher.getId());
                List<Course> courses = courseFile.loadList();
                if (courses == null) courses = new ArrayList<>();
                courses.add(newCourse);
                try {
                    courseFile.saveList(courses);
                    loadCourses(model);
                    showSuccess("Course added successfully!");
                } catch (Exception e) {
                    showError("Failed to save course: " + e.getMessage());
                }
            }
        }
    }

    // -------------------- Assignments Panel --------------------
    private JPanel createAssignmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Assignment Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addButton = createStyledButton("Add Assignment", new Color(70, 130, 180));
        buttonsPanel.add(addButton);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Assignment table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"Title", "Course", "Due Date", "Actions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return column == 3; }
        };

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(3).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(3).setCellEditor(new ButtonEditor(new JCheckBox(), table, "Assignments"));
        styleTable(table);

        loadAssignments(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        addButton.addActionListener(e -> addAssignment(model));

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    private void loadAssignments(DefaultTableModel model) {
        model.setRowCount(0);
        List<Assignment> assignments = assignmentFile.loadList();
        List<Course> courses = courseFile.loadList();

        if (assignments != null && courses != null) {
            for (Assignment a : assignments) {
                if (teacher.getId().equals(a.getTeacherId())) {
                    String courseName = "";
                    for (Course c : courses) {
                        if (c.getCourseCode().equals(a.getCourseCode())) {
                            courseName = c.getCourseName();
                            break;
                        }
                    }
                    model.addRow(new Object[]{a.getTitle(), courseName, a.getDueDate(), "Edit/Delete"});
                }
            }
        }
    }

    private void addAssignment(DefaultTableModel model) {
        List<Course> courses = courseFile.loadList();
        List<String> teacherCourses = new ArrayList<>();
        if (courses != null) {
            for (Course c : courses) {
                if (teacher.getId().equals(c.getAssignedTeacherId())) {
                    teacherCourses.add(c.getCourseCode() + " - " + c.getCourseName());
                }
            }
        }

        if (teacherCourses.isEmpty()) {
            showError("You don't have any courses to assign.");
            return;
        }

        JComboBox<String> courseCombo = new JComboBox<>(teacherCourses.toArray(new String[0]));
        JTextField titleField = new JTextField();
        JTextField dueDateField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("Course:"));
        panel.add(courseCombo);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Due Date (YYYY-MM-DD):"));
        panel.add(dueDateField);

        int ans = JOptionPane.showConfirmDialog(this, panel, "Add New Assignment",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ans == JOptionPane.OK_OPTION) {
            String selectedCourse = (String) courseCombo.getSelectedItem();
            String courseCode = selectedCourse.split(" - ")[0];
            String title = titleField.getText().trim();
            String dueDate = dueDateField.getText().trim();

            if (!title.isEmpty() && !dueDate.isEmpty()) {
                Assignment newAssignment = new Assignment(courseCode, teacher.getId(), title, dueDate);

                List<Assignment> assignments = assignmentFile.loadList();
                if (assignments == null) assignments = new ArrayList<>();
                assignments.add(newAssignment);

                try {
                    assignmentFile.saveList(assignments);
                    loadAssignments(model);
                    showSuccess("Assignment added successfully!");
                } catch (Exception e) {
                    showError("Failed to save assignment: " + e.getMessage());
                }
            }
        }
    }

    // -------------------- Results Panel --------------------
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Result Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addButton = createStyledButton("Add Result", new Color(70, 130, 180));
        buttonsPanel.add(addButton);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Result table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"Student ID", "Course", "Marks", "Grade", "Actions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return column == 4; }
        };

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox(), table, "Results"));
        styleTable(table);

        loadResults(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        addButton.addActionListener(e -> addResult(model));

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    private void loadResults(DefaultTableModel model) {
        model.setRowCount(0);
        List<Result> results = resultFile.loadList();
        List<Course> courses = courseFile.loadList();

        if (results != null && courses != null) {
            for (Result r : results) {
                if (teacher.getId().equals(r.getTeacherId())) {
                    String courseName = "";
                    for (Course c : courses) {
                        if (c.getCourseCode().equals(r.getCourseCode())) {
                            courseName = c.getCourseName();
                            break;
                        }
                    }
                    model.addRow(new Object[]{r.getStudentId(), courseName, r.getMarks(), r.getGrade(), "Edit/Delete"});
                }
            }
        }
    }

    private void addResult(DefaultTableModel model) {
        List<Course> courses = courseFile.loadList();
        List<String> teacherCourses = new ArrayList<>();
        if (courses != null) {
            for (Course c : courses) {
                if (teacher.getId().equals(c.getAssignedTeacherId())) {
                    teacherCourses.add(c.getCourseCode() + " - " + c.getCourseName());
                }
            }
        }

        if (teacherCourses.isEmpty()) {
            showError("You don't have any courses to add results for.");
            return;
        }

        JComboBox<String> courseCombo = new JComboBox<>(teacherCourses.toArray(new String[0]));
        JTextField studentIdField = new JTextField();
        JTextField marksField = new JTextField();
        JTextField gradeField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("Course:"));
        panel.add(courseCombo);
        panel.add(new JLabel("Student ID:"));
        panel.add(studentIdField);
        panel.add(new JLabel("Marks:"));
        panel.add(marksField);
        panel.add(new JLabel("Grade:"));
        panel.add(gradeField);

        int ans = JOptionPane.showConfirmDialog(this, panel, "Add New Result",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ans == JOptionPane.OK_OPTION) {
            String selectedCourse = (String) courseCombo.getSelectedItem();
            String courseCode = selectedCourse.split(" - ")[0];
            String studentId = studentIdField.getText().trim();
            String marks = marksField.getText().trim();
            String grade = gradeField.getText().trim();

            if (!studentId.isEmpty() && !marks.isEmpty() && !grade.isEmpty()) {
                Result newResult = new Result(courseCode, teacher.getId(), studentId, marks, grade);

                List<Result> results = resultFile.loadList();
                if (results == null) results = new ArrayList<>();
                results.add(newResult);

                try {
                    resultFile.saveList(results);
                    loadResults(model);
                    showSuccess("Result added successfully!");
                } catch (Exception e) {
                    showError("Failed to save result: " + e.getMessage());
                }
            }
        }
    }

    // -------------------- Notices Panel --------------------
    private JPanel createNoticesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Notice Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addButton = createStyledButton("Add Notice", new Color(70, 130, 180));
        buttonsPanel.add(addButton);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Notice table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"Title", "Content", "Actions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return column == 2; }
        };

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(2).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(2).setCellEditor(new ButtonEditor(new JCheckBox(), table, "Notices"));
        styleTable(table);

        loadNotices(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        addButton.addActionListener(e -> addNotice(model));

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    private void loadNotices(DefaultTableModel model) {
        model.setRowCount(0);
        List<Notice> notices = noticeFile.loadList();
        if (notices != null) {
            for (Notice n : notices) {
                if (teacher.getId().equals(n.getTeacherId())) {
                    String content = (n == null) ? "" : Objects.toString(n.getContent(), "");
                    String shortContent = content.length() > 50 ? content.substring(0, 50) + "..." : content;
                    model.addRow(new Object[]{n.getTitle(), shortContent, "Edit/Delete"});
                }
            }
        }
    }

    private void addNotice(DefaultTableModel model) {
        JTextField titleField = new JTextField();
        JTextArea contentArea = new JTextArea(5, 20);
        JScrollPane contentScroll = new JScrollPane(contentArea);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel(new GridLayout(2, 1, 8, 8));
        top.add(new JLabel("Title:"));
        top.add(titleField);
        panel.add(top, BorderLayout.NORTH);
        panel.add(new JLabel("Content:"), BorderLayout.WEST);
        panel.add(contentScroll, BorderLayout.CENTER);

        int ans = JOptionPane.showConfirmDialog(this, panel, "Add New Notice",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ans == JOptionPane.OK_OPTION) {
            String title = titleField.getText().trim();
            String content = contentArea.getText().trim();

            if (!title.isEmpty() && !content.isEmpty()) {
                Notice newNotice = new Notice(teacher.getId(), title, content);
                List<Notice> notices = noticeFile.loadList();
                if (notices == null) notices = new ArrayList<>();
                notices.add(newNotice);

                try {
                    noticeFile.saveList(notices);
                    loadNotices(model);
                    showSuccess("Notice added successfully!");
                } catch (Exception e) {
                    showError("Failed to save notice: " + e.getMessage());
                }
            }
        }
    }

    // -------------------- Attendance Panel --------------------
    private JPanel createAttendancePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel headerLabel = new JLabel("Attendance Management");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLACK);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);

        JButton addButton = createStyledButton("Add Attendance", new Color(70, 130, 180));
        buttonsPanel.add(addButton);

        headerPanel.add(headerLabel, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Attendance table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"Student ID", "Course", "Date", "Status", "Actions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return column == 4; }
        };

        JTable table = new JTable(model);
        table.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox(), table, "Attendance"));
        styleTable(table);

        loadAttendance(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        addButton.addActionListener(e -> addAttendance(model));

        // Add components to panel
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    private void loadAttendance(DefaultTableModel model) {
        model.setRowCount(0);
        List<Attendance> attendances = attendanceFile.loadList();
        List<Course> courses = courseFile.loadList();

        if (attendances != null && courses != null) {
            for (Attendance a : attendances) {
                if (teacher.getId().equals(a.getTeacherId())) {
                    String courseName = "";
                    for (Course c : courses) {
                        if (c.getCourseCode().equals(a.getCourseCode())) {
                            courseName = c.getCourseName();
                            break;
                        }
                    }
                    model.addRow(new Object[]{
                            a.getStudentId(),
                            courseName,
                            a.getDate(),
                            a.isPresent() ? "Present" : "Absent",
                            "Edit/Delete"
                    });
                }
            }
        }
    }

    private void addAttendance(DefaultTableModel model) {
        List<Course> courses = courseFile.loadList();
        List<String> teacherCourses = new ArrayList<>();
        if (courses != null) {
            for (Course c : courses) {
                if (teacher.getId().equals(c.getAssignedTeacherId())) {
                    teacherCourses.add(c.getCourseCode() + " - " + c.getCourseName());
                }
            }
        }

        if (teacherCourses.isEmpty()) {
            showError("You don't have any courses to add attendance for.");
            return;
        }

        JComboBox<String> courseCombo = new JComboBox<>(teacherCourses.toArray(new String[0]));
        JTextField studentIdField = new JTextField();
        JTextField dateField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Present", "Absent"});

        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("Course:"));
        panel.add(courseCombo);
        panel.add(new JLabel("Student ID:"));
        panel.add(studentIdField);
        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        panel.add(dateField);
        panel.add(new JLabel("Status:"));
        panel.add(statusCombo);

        int ans = JOptionPane.showConfirmDialog(this, panel, "Add Attendance Record",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ans == JOptionPane.OK_OPTION) {
            String selectedCourse = (String) courseCombo.getSelectedItem();
            String courseCode = selectedCourse.split(" - ")[0];
            String studentId = studentIdField.getText().trim();
            String date = dateField.getText().trim();
            boolean isPresent = "Present".equals(statusCombo.getSelectedItem());

            if (!studentId.isEmpty() && !date.isEmpty()) {
                Attendance newAttendance = new Attendance(courseCode, teacher.getId(), studentId, date, isPresent);

                List<Attendance> attendances = attendanceFile.loadList();
                if (attendances == null) attendances = new ArrayList<>();
                attendances.add(newAttendance);

                try {
                    attendanceFile.saveList(attendances);
                    loadAttendance(model);
                    showSuccess("Attendance record added successfully!");
                } catch (Exception e) {
                    showError("Failed to save attendance: " + e.getMessage());
                }
            }
        }
    }

    // -------------------- Helper Methods --------------------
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

    // -------------------- Table Button Renderer/Editor --------------------
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() { setOpaque(true); }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                      boolean isSelected, boolean hasFocus, int row, int column) {
            setText("Edit/Delete");
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private boolean isPushed;
        private final JTable table;
        private final String panelType;

        public ButtonEditor(JCheckBox checkBox, JTable table, String panelType) {
            super(checkBox);
            this.table = table;
            this.panelType = panelType;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                    boolean isSelected, int row, int column) {
            button.setText(value == null ? "" : value.toString());
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                int row = table.getEditingRow();
                int choice = JOptionPane.showConfirmDialog(table,
                        "What would you like to do with this " + panelType.toLowerCase() + " record?",
                        panelType + " Management",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                DefaultTableModel model = (DefaultTableModel) table.getModel();

                if (choice == JOptionPane.YES_OPTION) {
                    editRecord(model, row, panelType);
                } else if (choice == JOptionPane.NO_OPTION) {
                    deleteRecord(model, row, panelType);
                }
            }
            isPushed = false;
            return button.getText();
        }

        private void editRecord(DefaultTableModel model, int row, String panelType) {
            switch (panelType) {
                case "Courses":     editCourse(model, row);     break;
                case "Assignments": editAssignment(model, row); break;
                case "Results":     editResult(model, row);     break;
                case "Notices":     editNotice(model, row);     break;
                case "Attendance":  editAttendance(model, row); break;
            }
        }

        private void deleteRecord(DefaultTableModel model, int row, String panelType) {
            int confirm = JOptionPane.showConfirmDialog(table,
                    "Are you sure you want to delete this record?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                switch (panelType) {
                    case "Courses":     deleteCourse(model, row);     break;
                    case "Assignments": deleteAssignment(model, row); break;
                    case "Results":     deleteResult(model, row);     break;
                    case "Notices":     deleteNotice(model, row);     break;
                    case "Attendance":  deleteAttendance(model, row); break;
                }
            }
        }

        // ---- Courses
        private void editCourse(DefaultTableModel model, int row) {
            String code = (String) model.getValueAt(row, 0);
            String name = (String) model.getValueAt(row, 1);

            JTextField codeField = new JTextField(code);
            JTextField nameField = new JTextField(name);

JPanel panel = new JPanel(new GridLayout(2, 2));

            panel.add(new JLabel("Course Code:")); panel.add(codeField);
            panel.add(new JLabel("Course Name:")); panel.add(nameField);

            int ans = JOptionPane.showConfirmDialog(table, panel, "Edit Course",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (ans == JOptionPane.OK_OPTION) {
                String newCode = codeField.getText().trim();
                String newName = nameField.getText().trim();

                if (!newCode.isEmpty() && !newName.isEmpty()) {
                    List<Course> courses = courseFile.loadList();
                    if (courses != null) {
                        for (Course c : courses) {
                            if (c.getCourseCode().equals(code) &&
                                    teacher.getId().equals(c.getAssignedTeacherId())) {
                                c.setCourseCode(newCode);
                                c.setCourseName(newName);
                                break;
                            }
                        }
                        try {
                            courseFile.saveList(courses);
                            loadCourses(model);
                            showSuccess("Course updated successfully!");
                        } catch (Exception e) {
                            showError("Failed to update course: " + e.getMessage());
                        }
                    }
                }
            }
        }

        private void deleteCourse(DefaultTableModel model, int row) {
            String code = (String) model.getValueAt(row, 0);

            List<Course> courses = courseFile.loadList();
            if (courses != null) {
                for (Iterator<Course> it = courses.iterator(); it.hasNext();) {
                    Course c = it.next();
                    if (c.getCourseCode().equals(code) &&
                            teacher.getId().equals(c.getAssignedTeacherId())) {
                        it.remove();
                        break;
                    }
                }
                try {
                    courseFile.saveList(courses);
                    loadCourses(model);
                    showSuccess("Course deleted successfully!");
                } catch (Exception e) {
                    showError("Failed to delete course: " + e.getMessage());
                }
            }
        }

        // ---- Assignments
        private void editAssignment(DefaultTableModel model, int row) {
            String title = (String) model.getValueAt(row, 0);
            String dueDate = (String) model.getValueAt(row, 2);

            JTextField titleField = new JTextField(title);
            JTextField dueDateField = new JTextField(dueDate);

            JPanel panel = new JPanel(new GridLayout(2, 2));
            panel.add(new JLabel("Title:"));
            panel.add(titleField);
            panel.add(new JLabel("Due Date:"));
            panel.add(dueDateField);

            int ans = JOptionPane.showConfirmDialog(table, panel, "Edit Assignment",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (ans == JOptionPane.OK_OPTION) {
                String newTitle = titleField.getText().trim();
                String newDueDate = dueDateField.getText().trim();

                if (!newTitle.isEmpty() && !newDueDate.isEmpty()) {
                    List<Assignment> assignments = assignmentFile.loadList();
                    if (assignments != null) {
                        for (Assignment a : assignments) {
                            if (a.getTitle().equals(title) &&
                                    teacher.getId().equals(a.getTeacherId())) {
                                a.setTitle(newTitle);
                                a.setDueDate(newDueDate);
                                break;
                            }
                        }
                        try {
                            assignmentFile.saveList(assignments);
                            loadAssignments(model);
                            showSuccess("Assignment updated successfully!");
                        } catch (Exception e) {
                            showError("Failed to update assignment: " + e.getMessage());
                        }
                    }
                }
            }
        }

        private void deleteAssignment(DefaultTableModel model, int row) {
            String title = (String) model.getValueAt(row, 0);

            List<Assignment> assignments = assignmentFile.loadList();
            if (assignments != null) {
                for (Iterator<Assignment> it = assignments.iterator(); it.hasNext();) {
                    Assignment a = it.next();
                    if (a.getTitle().equals(title) &&
                            teacher.getId().equals(a.getTeacherId())) {
                        it.remove();
                        break;
                    }
                }
                try {
                    assignmentFile.saveList(assignments);
                    loadAssignments(model);
                    showSuccess("Assignment deleted successfully!");
                } catch (Exception e) {
                    showError("Failed to delete assignment: " + e.getMessage());
                }
            }
        }

        // ---- Results
        private void editResult(DefaultTableModel model, int row) {
            String studentId = (String) model.getValueAt(row, 0);
            String marks = (String) model.getValueAt(row, 2);
            String grade = (String) model.getValueAt(row, 3);

            JTextField marksField = new JTextField(marks);
            JTextField gradeField = new JTextField(grade);

            JPanel panel = new JPanel(new GridLayout(2, 2));
            panel.add(new JLabel("Marks:"));
            panel.add(marksField);
            panel.add(new JLabel("Grade:"));
            panel.add(gradeField);

            int ans = JOptionPane.showConfirmDialog(table, panel, "Edit Result",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (ans == JOptionPane.OK_OPTION) {
                String newMarks = marksField.getText().trim();
                String newGrade = gradeField.getText().trim();

                if (!newMarks.isEmpty() && !newGrade.isEmpty()) {
                    List<Result> results = resultFile.loadList();
                    if (results != null) {
                        for (Iterator<Result> it = results.iterator(); it.hasNext();) {
                            Result r = it.next();
                            if (r != null
                                    && r.getStudentId() != null
                                    && r.getTeacherId() != null
                                    && r.getStudentId().equals(studentId)
                                    && r.getTeacherId().equals(teacher.getId())) {
                                r.setMarks(newMarks);
                                r.setGrade(newGrade);
                                break;
                            }
                        }
                        try {
                            resultFile.saveList(results);
                            loadResults(model);
                            showSuccess("Result updated successfully!");
                        } catch (Exception e) {
                            showError("Failed to update result: " + e.getMessage());
                        }
                    }
                }
            }
        }

        private void deleteResult(DefaultTableModel model, int row) {
            String studentId = (String) model.getValueAt(row, 0);

            List<Result> results = resultFile.loadList();
            if (results != null) {
                for (Iterator<Result> it = results.iterator(); it.hasNext();) {
                    Result r = it.next();
                    if (r.getStudentId().equals(studentId) &&
                            r.getTeacherId().equals(teacher.getId())) {
                        it.remove();
                        break;
                    }
                }
                try {
                    resultFile.saveList(results);
                    loadResults(model);
                    showSuccess("Result deleted successfully!");
                } catch (Exception e) {
                    showError("Failed to delete result: " + e.getMessage());
                }
            }
        }

        // ---- Notices
        private void editNotice(DefaultTableModel model, int row) {
            String title = (String) model.getValueAt(row, 0);
            String content = (String) model.getValueAt(row, 1);

            JTextField titleField = new JTextField(title);
            JTextArea contentArea = new JTextArea(content);
            JScrollPane contentScroll = new JScrollPane(contentArea);

            JPanel panel = new JPanel(new BorderLayout());
            panel.add(new JLabel("Title:"), BorderLayout.NORTH);
            panel.add(titleField, BorderLayout.CENTER);
            panel.add(new JLabel("Content:"), BorderLayout.WEST);
            panel.add(contentScroll, BorderLayout.SOUTH);

            int ans = JOptionPane.showConfirmDialog(table, panel, "Edit Notice",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (ans == JOptionPane.OK_OPTION) {
                String newTitle = titleField.getText().trim();
                String newContent = contentArea.getText().trim();

                if (!newTitle.isEmpty() && !newContent.isEmpty()) {
                    List<Notice> notices = noticeFile.loadList();
                    if (notices != null) {
                        for (Notice n : notices) {
                            if (n.getTitle().equals(title) &&
                                    teacher.getId().equals(n.getTeacherId())) {
                                n.setTitle(newTitle);
                                n.setContent(newContent);
                                break;
                            }
                        }
                        try {
                            noticeFile.saveList(notices);
                            loadNotices(model);
                            showSuccess("Notice updated successfully!");
                        } catch (Exception e) {
                            showError("Failed to update notice: " + e.getMessage());
                        }
                    }
                }
            }
        }

        private void deleteNotice(DefaultTableModel model, int row) {
            String title = (String) model.getValueAt(row, 0);

            List<Notice> notices = noticeFile.loadList();
            if (notices != null) {
                for (Iterator<Notice> it = notices.iterator(); it.hasNext();) {
                    Notice n = it.next();
                    if (n.getTitle().equals(title) &&
                            n.getTeacherId().equals(teacher.getId())) {
                        it.remove();
                        break;
                    }
                }
                try {
                    noticeFile.saveList(notices);
                    loadNotices(model);
                    showSuccess("Notice deleted successfully!");
                } catch (Exception e) {
                    showError("Failed to delete notice: " + e.getMessage());
                }
            }
        }

        // ---- Attendance
        private void editAttendance(DefaultTableModel model, int row) {
            String studentId = (String) model.getValueAt(row, 0);
            String date = (String) model.getValueAt(row, 2);
            String status = (String) model.getValueAt(row, 3);

            JTextField dateField = new JTextField(date);
            JComboBox<String> statusCombo = new JComboBox<>(new String[] { "Present", "Absent" });
            statusCombo.setSelectedItem(status);

            JPanel panel = new JPanel(new GridLayout(2, 2));
            panel.add(new JLabel("Date:"));
            panel.add(dateField);
            panel.add(new JLabel("Status:"));
            panel.add(statusCombo);

            int ans = JOptionPane.showConfirmDialog(table, panel, "Edit Attendance",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (ans == JOptionPane.OK_OPTION) {
                String newDate = dateField.getText().trim();
                boolean newStatus = "Present".equals(statusCombo.getSelectedItem());

                if (!newDate.isEmpty()) {
                    List<Attendance> attendances = attendanceFile.loadList();
                    if (attendances != null) {
                        for (Attendance a : attendances) {
                            if (a.getStudentId().equals(studentId) &&
                                    a.getTeacherId().equals(teacher.getId())) {
                                a.setDate(newDate);
                                a.setPresent(newStatus);
                                break;
                            }
                        }
                        try {
                            attendanceFile.saveList(attendances);
                            loadAttendance(model);
                            showSuccess("Attendance updated successfully!");
                        } catch (Exception e) {
                            showError("Failed to update attendance: " + e.getMessage());
                        }
                    }
                }
            }
        }

        private void deleteAttendance(DefaultTableModel model, int row) {
            String studentId = (String) model.getValueAt(row, 0);

            List<Attendance> attendances = attendanceFile.loadList();
            if (attendances != null) {
                for (Iterator<Attendance> it = attendances.iterator(); it.hasNext();) {
                    Attendance a = it.next();
                    if (a.getStudentId().equals(studentId) &&
                            a.getTeacherId().equals(teacher.getId())) {
                        it.remove();
                        break;
                    }
                }
                try {
                    attendanceFile.saveList(attendances);
                    loadAttendance(model);
                    showSuccess("Attendance record deleted successfully!");
                } catch (Exception e) {
                    showError("Failed to delete attendance: " + e.getMessage());
                }
            }
        }
    }
}