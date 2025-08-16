package labtask.ui;

import labtask.model.Student;
import labtask.model.Teacher;
import util.FileHandler;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;

public class LoginPanel extends JFrame {
    private JComboBox<String> userTypeCombo;
    private JTextField idField;
    private JPasswordField passField;
    private JButton loginButton;
    private JLabel backLabel;
    private boolean darkTheme = false;

    public LoginPanel() {
        setTitle("Login - Sylhet Metropolitan University");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));

        // Main panel with modern styling
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Card panel for login form
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new BorderLayout());
        loginCard.setBackground(Color.WHITE);
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)), // Outer border
                new EmptyBorder(20, 20, 20, 20) // Inner padding
        ));

        // Header panel with logo and title
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(20, 20, 30, 20));

        JLabel titleLabel = new JLabel("Sylhet Metropolitan University");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(60, 60, 60));

        headerPanel.add(titleLabel, BorderLayout.WEST);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // User Type
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel userTypeLabel = new JLabel("User Type:");
        userTypeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(userTypeLabel, gbc);

        userTypeCombo = new JComboBox<>(new String[] { "Student", "Teacher", "Admin" });
        userTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userTypeCombo.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(userTypeCombo, gbc);

        // ID
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(idLabel, gbc);

        idField = new JTextField();
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        idField.setPreferredSize(new Dimension(300, 40));
        idField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 10, 5, 10)));
        gbc.gridx = 1;
        formPanel.add(idField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(passLabel, gbc);

        passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passField.setPreferredSize(new Dimension(300, 40));
        passField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 10, 5, 10)));
        gbc.gridx = 1;
        formPanel.add(passField, gbc);

        // Login button
        gbc.gridx = 1;
        gbc.gridy++;
        gbc.insets = new Insets(20, 10, 10, 10);
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setPreferredSize(new Dimension(300, 45));
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        formPanel.add(loginButton, gbc);

        // Add components to the login card
        loginCard.add(headerPanel, BorderLayout.NORTH);
        loginCard.add(formPanel, BorderLayout.CENTER);

        // Center the login card in the main panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(loginCard);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setOpaque(false);

        backLabel = new JLabel("← Back to Welcome Page");
        backLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        backLabel.setForeground(new Color(70, 130, 180));
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                goBack();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                backLabel.setForeground(new Color(70, 130, 180).darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                backLabel.setForeground(new Color(70, 130, 180));
            }
        });

        bottomPanel.add(backLabel);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // Login action (same functionality as original)
        loginButton.addActionListener(e -> {
            String userType = (String) userTypeCombo.getSelectedItem();
            String id = idField.getText().trim();
            String pass = new String(passField.getPassword());

            if (id.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter ID and password");
                return;
            }

            if (userType.equals("Admin")) {
                // Fixed admin login
                if (id.equals("admin") && pass.equals("admin123")) {
                    JOptionPane.showMessageDialog(this, "Admin login successful!");
                    AdminPanel adminFrame = new AdminPanel(); // extends JFrame
                    adminFrame.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid admin credentials");
                }
                return;
            }

            if (userType.equals("Student")) {
                FileHandler<Student> studentFile = new FileHandler<>("students.dat");
                List<Student> students = studentFile.loadList();
                for (Student s : students) {
                    if (s.getId().equals(id) && s.getPassword().equals(pass)) {
                        JOptionPane.showMessageDialog(this, "Student login successful!");
                        StudentPanel studentFrame = new StudentPanel(s);
                        studentFrame.setVisible(true);
                        dispose();
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "Invalid student ID or password");
            } else {
                FileHandler<Teacher> teacherFile = new FileHandler<>("teachers.dat");
                List<Teacher> teachers = teacherFile.loadList();
                for (Teacher t : teachers) {
                    if (t.getId().equals(id) && t.getPassword().equals(pass)) {
                        JOptionPane.showMessageDialog(this, "Teacher login successful!");
                        TeacherPanel teacherFrame = new TeacherPanel(t);
                        teacherFrame.setVisible(true);
                        dispose();
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "Invalid teacher ID or password");
            }
        });
    }

    private void goBack() {
        new MainFrame();
        dispose();
    }
}