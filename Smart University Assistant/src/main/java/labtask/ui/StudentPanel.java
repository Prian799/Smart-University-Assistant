package labtask.ui;

import labtask.model.Student;
import util.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class StudentPanel extends JFrame {
    private Student student;

    //private final util.FileHandler<model.StudentProfile> profileFile = new util.FileHandler<>("student_profiles.dat");

    private final CardLayout contentCardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(contentCardLayout);
    private final String[] menuItems = { "Dashboard", "Workshop", "Notices", "Results", "Resume Builder",
            "CGPA Calculator" };
    private final JPanel[] menuItemPanels = new JPanel[menuItems.length];
    private int activeMenuIndex = 0;

    public StudentPanel(Student student) {
        this.student = student;
        setTitle("Student Panel - " + student.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 700));
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        // Sidebar
        JPanel sidebarPanel = createSidebar();
        mainPanel.add(sidebarPanel, BorderLayout.WEST);

        // Content panel
        contentPanel.setBackground(new Color(52, 73, 94));
        initializeContentPanels();
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createSidebar() {
        JPanel sidebarPanel = new JPanel(new BorderLayout());
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setBackground(new Color(52, 73, 94));

        // Header
        JPanel sidebarHeader = new JPanel();
        sidebarHeader.setLayout(new BoxLayout(sidebarHeader, BoxLayout.Y_AXIS));
        sidebarHeader.setBackground(new Color(52, 73, 94));
        sidebarHeader.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel titleLabel = new JLabel("Student Panel");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(student.getName());
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        subtitleLabel.setAlignmentX(CENTER_ALIGNMENT);

        sidebarHeader.add(titleLabel);
        sidebarHeader.add(Box.createVerticalStrut(5));
        sidebarHeader.add(subtitleLabel);

        // Menu
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(52, 73, 94));
        menuPanel.setBorder(BorderFactory.createEmptyBorder());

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

        // Footer
        JPanel sidebarFooter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        sidebarFooter.setBackground(new Color(52, 73, 94));
        sidebarFooter.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setPreferredSize(new Dimension(200, 40));
        logoutButton.addActionListener(e -> {
            new MainFrame();
            dispose();
        });
        sidebarFooter.add(logoutButton);

        sidebarPanel.add(sidebarHeader, BorderLayout.NORTH);
        sidebarPanel.add(menuPanel, BorderLayout.CENTER);
        sidebarPanel.add(sidebarFooter, BorderLayout.SOUTH);

        return sidebarPanel;
    }

    private void initializeContentPanels() {
        contentPanel.add(createDashboardPanel(), "Dashboard");
        contentPanel.add(Workshop(), "Workshop");
        contentPanel.add(createNoticesPanel(), "Notices");
        contentPanel.add(createResultsPanel(), "Results");
        contentPanel.add(createResumeBuilderPanel(), "Resume Builder");
        contentPanel.add(createCgpaCalculatorPanel(), "CGPA Calculator");

    }

    private JPanel createMenuItem(String text, boolean isActive) {
        JPanel menuItem = new JPanel(new BorderLayout());
        menuItem.setBackground(isActive ? new Color(52, 152, 219) : new Color(52, 73, 94));
        menuItem.setBorder(new EmptyBorder(12, 15, 12, 15));
        menuItem.setMaximumSize(new Dimension(250, 50));

        JLabel iconLabel = new JLabel("•");
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel textLabel = new JLabel(text);
        textLabel.setForeground(Color.WHITE);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        menuItem.add(iconLabel, BorderLayout.WEST);
        menuItem.add(textLabel, BorderLayout.CENTER);

        return menuItem;
    }

    private void setActiveMenu(int index) {
        if (index != activeMenuIndex) {
            menuItemPanels[activeMenuIndex].setBackground(new Color(41, 128, 185));
            menuItemPanels[index].setBackground(new Color(52, 152, 219));
            activeMenuIndex = index;
            contentCardLayout.show(contentPanel, menuItems[index]);
        }
    }

    // Panel to hold semesters dynamically
    private JPanel semesterPanel;

    // Hardcoded department -> semester -> courses
    private Map<String, Map<String, List<String>>> departmentCourses = new HashMap<>();

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ===== Header =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 240, 240));
        headerPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("Student Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);

        headerPanel.add(titleLabel, BorderLayout.WEST);

        // ===== Department Buttons =====
        JPanel deptPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        deptPanel.setBackground(new Color(240, 240, 240));

        String[] departments = { "CSE", "EEE", "BBA", "ENG" };
        for (String dept : departments) {
            JButton btn = new JButton(dept);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setPreferredSize(new Dimension(80, 35)); // Small buttons
            btn.addActionListener(e -> showSemesters(dept));
            deptPanel.add(btn);
        }

        // ===== Semester Panel =====
        semesterPanel = new JPanel(new GridLayout(4, 3, 10, 10));
        semesterPanel.setBackground(new Color(240, 240, 240));

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(deptPanel, BorderLayout.CENTER);
        panel.add(semesterPanel, BorderLayout.SOUTH);

        // Initialize courses & load default department
        initializeCourses();
        showSemesters("CSE");

        return panel;
    }

    // ===== Data Initialization =====
    private void initializeCourses() {
        // Example data for each department & semester
        departmentCourses = new HashMap<>();

        // CSE
        Map<String, List<String>> cse = new LinkedHashMap<>();
        for (int i = 1; i <= 12; i++) {
            cse.put("Semester " + i, Arrays.asList(
                    "Programming Fundamentals (3 cr)",
                    "Data Structures (3 cr)",
                    "Database Systems (4 cr)"));
        }
        departmentCourses.put("CSE", cse);

        // EEE
        Map<String, List<String>> eee = new LinkedHashMap<>();
        for (int i = 1; i <= 12; i++) {
            eee.put("Semester " + i, Arrays.asList(
                    "Electrical Circuits (3 cr)",
                    "Electronics I (3 cr)",
                    "Signals & Systems (4 cr)"));
        }
        departmentCourses.put("EEE", eee);

        // BBA
        Map<String, List<String>> bba = new LinkedHashMap<>();
        for (int i = 1; i <= 12; i++) {
            bba.put("Semester " + i, Arrays.asList(
                    "Business Communication (3 cr)",
                    "Principles of Management (3 cr)",
                    "Accounting I (4 cr)"));
        }
        departmentCourses.put("BBA", bba);

        // ENG
        Map<String, List<String>> eng = new LinkedHashMap<>();
        for (int i = 1; i <= 12; i++) {
            eng.put("Semester " + i, Arrays.asList(
                    "English Literature I (3 cr)",
                    "Grammar & Composition (3 cr)",
                    "Creative Writing (4 cr)"));
        }
        departmentCourses.put("ENG", eng);
    }

    // ===== Semester Display =====
    private void showSemesters(String dept) {
        semesterPanel.removeAll();

        if (!departmentCourses.containsKey(dept)) {
            JOptionPane.showMessageDialog(null, "No data for department " + dept);
            return;
        }

        for (String sem : departmentCourses.get(dept).keySet()) {
            JPanel card = new JPanel(new BorderLayout(5, 5));
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
            card.setBackground(Color.WHITE);
            card.setPreferredSize(new Dimension(120, 90)); // Small cards

            JLabel semLabel = new JLabel(sem, SwingConstants.CENTER);
            semLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            semLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

            JButton viewBtn = new JButton("Details");
            viewBtn.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            viewBtn.setPreferredSize(new Dimension(70, 20));
            viewBtn.addActionListener(e -> showSemesterDetails(dept, sem));

            card.add(semLabel, BorderLayout.CENTER);
            card.add(viewBtn, BorderLayout.SOUTH);

            semesterPanel.add(card);
        }

        semesterPanel.revalidate();
        semesterPanel.repaint();
    }

    // ===== Semester Details Popup =====
    private void showSemesterDetails(String dept, String sem) {
        List<String> courses = departmentCourses.get(dept).get(sem);
        int totalCredits = 0;
        StringBuilder details = new StringBuilder("Courses for " + sem + ":\n\n");

        for (String c : courses) {
            details.append("- ").append(c).append("\n");
            String creditStr = c.substring(c.lastIndexOf("(") + 1, c.lastIndexOf(" cr)"));
            totalCredits += Integer.parseInt(creditStr.trim());
        }

        details.append("\nTotal Credits: ").append(totalCredits);
        details.append("\nDuration: 6 months");
        details.append("\nVarsity Total Credits: 160");

        JOptionPane.showMessageDialog(null, details.toString(), sem + " Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // cgpa

    // Helper method to create a styled JButton
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Optional hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    // Helper method to style JTable
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setGridColor(new Color(200, 200, 200));
        table.setSelectionBackground(new Color(100, 150, 200));
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(230, 230, 230));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setFillsViewportHeight(true);
    }

    // Optional: keep this handy if you want to use it elsewhere
    private String scholarshipFor(double cgpa) {
        if (cgpa >= 3.90)
            return "Merit A – 100% tuition waiver";
        if (cgpa >= 3.75)
            return "Merit B – 50% tuition waiver";
        if (cgpa >= 3.50)
            return "Merit C – 25% tuition waiver";
        return "No scholarship available";
    }

    private JPanel createCgpaCalculatorPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        JLabel title = new JLabel("CGPA Calculator");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // Buttons
        JButton addRow = createStyledButton("Add Row", new Color(70, 130, 180));
        JButton removeRow = createStyledButton("Remove Selected", new Color(200, 70, 70));
        JButton calcBtn = createStyledButton("Calculate CGPA", new Color(50, 150, 100));
        JButton applyBtn = createStyledButton("Apply Scholarship", new Color(100, 130, 180));

        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.WEST);
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btns.add(addRow);
        btns.add(removeRow);
        btns.add(calcBtn);
        btns.add(applyBtn);
        top.add(btns, BorderLayout.EAST);

        // Table
        DefaultTableModel model = new DefaultTableModel(new String[] { "Subject", "CGPA", "Credit" }, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return true;
            }
        };
        JTable table = new JTable(model);
        styleTable(table);

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder());

        // Result area
        JLabel cgpaLabel = new JLabel("CGPA: --");
        cgpaLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel scholLabel = new JLabel("Scholarship: --");
        scholLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JPanel result = new JPanel(new GridLayout(1, 2, 10, 0));
        result.setBorder(new EmptyBorder(15, 0, 0, 0));
        result.add(cgpaLabel);
        result.add(scholLabel);

        // Actions
        addRow.addActionListener(e -> model.addRow(new Object[] { "", "", "" }));

        removeRow.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0)
                model.removeRow(row);
            else
                JOptionPane.showMessageDialog(panel, "Select a row to remove.", "Info",
                        JOptionPane.INFORMATION_MESSAGE);
        });

        calcBtn.addActionListener(e -> {
            double gpSum = 0.0, crSum = 0.0;
            for (int i = 0; i < model.getRowCount(); i++) {
                String subj = String.valueOf(model.getValueAt(i, 0)).trim();
                String cgpaStr = String.valueOf(model.getValueAt(i, 1)).trim();
                String crStr = String.valueOf(model.getValueAt(i, 2)).trim();
                if (subj.isEmpty() && cgpaStr.isEmpty() && crStr.isEmpty())
                    continue;

                try {
                    double cg = Double.parseDouble(cgpaStr);
                    double cr = Double.parseDouble(crStr);
                    if (cg < 0 || cg > 4.0 || cr <= 0)
                        throw new NumberFormatException();
                    gpSum += cg * cr;
                    crSum += cr;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel,
                            "Row " + (i + 1) + ": enter valid CGPA (0.0–4.0) and positive Credit.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            if (crSum == 0) {
                cgpaLabel.setText("CGPA: --");
                scholLabel.setText("Scholarship: --");
                return;
            }

            double cgpa = Math.round((gpSum / crSum) * 100.0) / 100.0;
            cgpaLabel.setText("CGPA: " + cgpa);
            scholLabel.setText("Scholarship: " + scholarshipFor(cgpa));

            // Remove all rows after calculation
            model.setRowCount(0);
        });

        applyBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, "Your scholarship application has been submitted.", "Submitted",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(sp, BorderLayout.CENTER);
        panel.add(result, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel Workshop() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ===== Header =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 240, 240));
        headerPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("My Workshop");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        // ===== My Ongoing Workshop Section =====
        JPanel ongoingPanel = new JPanel();
        ongoingPanel.setLayout(new BoxLayout(ongoingPanel, BoxLayout.Y_AXIS));
        ongoingPanel.setBackground(new Color(240, 240, 240));
        ongoingPanel.setBorder(BorderFactory.createTitledBorder("My Ongoing Workshop"));

        JScrollPane ongoingScroll = new JScrollPane(ongoingPanel);
        ongoingScroll.setBorder(BorderFactory.createEmptyBorder());

        // ===== Available Workshops Section =====
        JPanel availablePanel = new JPanel();
        availablePanel.setLayout(new BoxLayout(availablePanel, BoxLayout.Y_AXIS));
        availablePanel.setBackground(new Color(240, 240, 240));
        availablePanel.setBorder(BorderFactory.createTitledBorder("Available Workshops"));

        // Example workshops data
        String[][] workshops = {
                { "Java Masterclass", "Advanced Java topics with hands-on projects", "Room 201", "10:00 AM - 1:00 PM",
                        "Dr. Alice Johnson" },
                { "Data Science Bootcamp", "Intro to Machine Learning & Data Analysis", "Lab 5", "2:00 PM - 5:00 PM",
                        "Prof. Mark Lee" },
                { "Public Speaking", "Improve communication & presentation skills", "Auditorium", "9:00 AM - 12:00 PM",
                        "Sarah Williams" }
        };

        for (String[] w : workshops) {
            JPanel card = new JPanel(new BorderLayout(5, 5));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200)),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)));

            JTextArea info = new JTextArea(
                    "Name: " + w[0] + "\n" +
                            "Details: " + w[1] + "\n" +
                            "Place: " + w[2] + "\n" +
                            "Time: " + w[3] + "\n" +
                            "Instructor: " + w[4]);
            info.setEditable(false);
            info.setBackground(Color.WHITE);
            info.setFont(new Font("Segoe UI", Font.PLAIN, 13));

            JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton purchaseBtn = new JButton("Purchase");
            JButton detailsBtn = new JButton("View Details");

            detailsBtn.addActionListener(e -> JOptionPane.showMessageDialog(
                    null,
                    "Workshop: " + w[0] + "\n" +
                            "Details: " + w[1] + "\n" +
                            "Place: " + w[2] + "\n" +
                            "Time: " + w[3] + "\n" +
                            "Instructor: " + w[4],
                    "Workshop Details",
                    JOptionPane.INFORMATION_MESSAGE));

            purchaseBtn.addActionListener(e -> {
                // Confirmation message
                JOptionPane.showMessageDialog(
                        null,
                        "You have successfully purchased: " + w[0],
                        "Purchase Confirmation",
                        JOptionPane.INFORMATION_MESSAGE);

                // Add to ongoing workshop list
                JPanel ongoingCard = new JPanel(new BorderLayout(5, 5));
                ongoingCard.setBackground(Color.WHITE);
                ongoingCard.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200)),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)));
                JTextArea ongoingInfo = new JTextArea(info.getText());
                ongoingInfo.setEditable(false);
                ongoingInfo.setBackground(Color.WHITE);
                ongoingInfo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                ongoingCard.add(ongoingInfo, BorderLayout.CENTER);

                ongoingPanel.add(ongoingCard);
                ongoingPanel.revalidate();
                ongoingPanel.repaint();

                // Remove from available list
                availablePanel.remove(card);
                availablePanel.revalidate();
                availablePanel.repaint();
            });

            btnPanel.add(purchaseBtn);
            btnPanel.add(detailsBtn);

            card.add(info, BorderLayout.CENTER);
            card.add(btnPanel, BorderLayout.SOUTH);
            availablePanel.add(card);
            availablePanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane availableScroll = new JScrollPane(availablePanel);
        availableScroll.setBorder(BorderFactory.createEmptyBorder());

        // ===== Main Layout =====
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 15, 15));
        centerPanel.setBackground(new Color(240, 240, 240));
        centerPanel.add(ongoingScroll);
        centerPanel.add(availableScroll);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createNoticesPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 240, 240));
        headerPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("Notices");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        // Placeholder content
        JLabel message = new JLabel("📢 Future Feature: We're working on this panel!");
        message.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        message.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(message, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 240, 240));
        headerPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel titleLabel = new JLabel("Results");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        // Placeholder content
        JLabel message = new JLabel("📊 Future Feature: We're working on this panel!");
        message.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        message.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(message, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createResumeBuilderPanel() {
    JPanel panel = new JPanel(new BorderLayout(15, 15));
    panel.setBackground(new Color(240, 240, 240));
    panel.setBorder(new EmptyBorder(20, 20, 20, 20));

    JLabel titleLabel = new JLabel("📝 Build Your Resume");
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    titleLabel.setForeground(Color.BLACK);

    JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
    JTextField nameField = new JTextField();
    JTextField educationField = new JTextField();
    JTextField skillsField = new JTextField();
    JTextField experienceField = new JTextField();
    JTextField projectsField = new JTextField();

    formPanel.add(new JLabel("Full Name:"));
    formPanel.add(nameField);
    formPanel.add(new JLabel("Education:"));
    formPanel.add(educationField);
    formPanel.add(new JLabel("Skills:"));
    formPanel.add(skillsField);
    formPanel.add(new JLabel("Experience:"));
    formPanel.add(experienceField);
    formPanel.add(new JLabel("Projects:"));
    formPanel.add(projectsField);

    JButton generateBtn = new JButton("Generate Resume");

    JTextArea resumeArea = new JTextArea(12, 40); // Bigger area
    resumeArea.setEditable(false);
    resumeArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    resumeArea.setBackground(Color.WHITE);

    JScrollPane scrollPane = new JScrollPane(resumeArea);

    generateBtn.addActionListener(e -> {
        String resume =
                "----- Resume -----\n\n" +
                "Name: " + nameField.getText() + "\n" +
                "Education: " + educationField.getText() + "\n" +
                "Skills: " + skillsField.getText() + "\n" +
                "Experience: " + experienceField.getText() + "\n" +
                "Projects: " + projectsField.getText();
        resumeArea.setText(resume);
    });

    panel.add(titleLabel, BorderLayout.NORTH);
    panel.add(formPanel, BorderLayout.CENTER);

    JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
    bottomPanel.add(generateBtn, BorderLayout.NORTH);
    bottomPanel.add(scrollPane, BorderLayout.CENTER);

    panel.add(bottomPanel, BorderLayout.SOUTH);

    return panel;
}


}