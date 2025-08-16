package labtask.ui;

import labtask.model.Student;
import labtask.model.Teacher;
import util.FileHandler;
import ui.components.*;
import ui.utils.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import labtask.ui.MainFrame;

public class RegisterPanel extends JFrame {
    private JComboBox<String> userTypeCombo;
    private ModernTextField idField, nameField, batchField, deptField, phoneField;
    private ModernPasswordField passField;
    private RoundedButton registerButton, backButton;

    public RegisterPanel() {
        setTitle("Register - Sylhet Metropolitan University");
        setSize(500, 500); // Slightly larger for better spacing
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UIConstants.BACKGROUND_COLOR);

        // Main card panel
        CardPanel mainCard = new CardPanel();
        mainCard.setLayout(new BorderLayout());
        mainCard.setPadding(20);
        add(mainCard, BorderLayout.CENTER);

        // Top label
        JLabel titleLabel = new JLabel("Register New User", SwingConstants.CENTER);
        titleLabel.setFont(UIConstants.TITLE_FONT);
        titleLabel.setForeground(UIConstants.TEXT_COLOR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        mainCard.add(titleLabel, BorderLayout.NORTH);

        // Form panel center
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        mainCard.add(formPanel, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.weightx = 1.0;

        // User type selection
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel userTypeLabel = new JLabel("User Type:");
        userTypeLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(userTypeLabel, gbc);

        userTypeCombo = new JComboBox<>(new String[] { "Student", "Teacher" });
        userTypeCombo.setFont(UIConstants.REGULAR_FONT);
        userTypeCombo.setBackground(Color.WHITE);
        gbc.gridx = 1;
        formPanel.add(userTypeCombo, gbc);

        // ID
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(idLabel, gbc);

        idField = new ModernTextField("Enter ID");
        idField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(idField, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(nameLabel, gbc);

        nameField = new ModernTextField("Enter Name");
        nameField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        // Batch (only for students)
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel batchLabel = new JLabel("Batch:");
        batchLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(batchLabel, gbc);

        batchField = new ModernTextField("Enter Batch");
        batchField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(batchField, gbc);

        // Department (only for students)
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(deptLabel, gbc);

        deptField = new ModernTextField("Enter Department");
        deptField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(deptField, gbc);

        // Phone
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(phoneLabel, gbc);

        phoneField = new ModernTextField("Enter Phone");
        phoneField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(UIConstants.REGULAR_FONT);
        formPanel.add(passLabel, gbc);

        passField = new ModernPasswordField("Enter Password");
        passField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        formPanel.add(passField, gbc);

        // Buttons panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        registerButton = new RoundedButton("Register");
        registerButton.setPreferredSize(new Dimension(120, 40));

        backButton = new RoundedButton("Back");
        backButton.setPreferredSize(new Dimension(120, 40));
        backButton.setGradientColors(UIConstants.TEXT_SECONDARY_COLOR, UIConstants.TEXT_SECONDARY_COLOR.darker());

        btnPanel.add(backButton);
        btnPanel.add(registerButton);
        mainCard.add(btnPanel, BorderLayout.SOUTH);

        // Initially hide batch and dept fields if Teacher selected
        userTypeCombo.addActionListener(e -> updateFields());
        updateFields();

        // Keep the same action listeners for register and back buttons
        registerButton.addActionListener(e -> {
            String userType = (String) userTypeCombo.getSelectedItem();
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String batch = batchField.getText().trim();
            String dept = deptField.getText().trim();
            String phone = phoneField.getText().trim();
            String pass = new String(passField.getPassword());

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty() || pass.isEmpty() ||
                    (userType.equals("Student") && (batch.isEmpty() || dept.isEmpty()))) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields");
                return;
            }

            if (userType.equals("Student")) {
                // Save student
                FileHandler<Student> studentFile = new FileHandler<>("students.dat");
                List<Student> students = studentFile.loadList();

                for (Student s : students) {
                    if (s.getId().equals(id)) {
                        JOptionPane.showMessageDialog(this, "Student ID already exists!");
                        return;
                    }
                }

                Student student = new Student(id, name, batch, dept, phone, pass);
                students.add(student);
                try {
                    studentFile.saveList(students);
                    JOptionPane.showMessageDialog(this, "Student registered successfully!");
                    new MainFrame();
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save student data");
                    ex.printStackTrace();
                }

            } else {
                // Save teacher
                FileHandler<Teacher> teacherFile = new FileHandler<>("teachers.dat");
                List<Teacher> teachers = teacherFile.loadList();

                for (Teacher t : teachers) {
                    if (t.getId().equals(id)) {
                        JOptionPane.showMessageDialog(this, "Teacher ID already exists!");
                        return;
                    }
                }

                Teacher teacher = new Teacher(id, name, phone, pass);
                teachers.add(teacher);
                try {
                    teacherFile.saveList(teachers);
                    JOptionPane.showMessageDialog(this, "Teacher registered successfully!");
                    new MainFrame();
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Failed to save teacher data");
                    ex.printStackTrace();
                }
            }
        });

        backButton.addActionListener(e -> {
            new MainFrame();
            dispose();
        });

        setVisible(true);
    }

    private void updateFields() {
        String userType = (String) userTypeCombo.getSelectedItem();
        boolean isStudent = userType.equals("Student");
        batchField.setEnabled(isStudent);
        deptField.setEnabled(isStudent);
        batchField.setVisible(isStudent);
        deptField.setVisible(isStudent);

        // Adjust layout after showing/hiding fields
        revalidate();
        repaint();
    }
}