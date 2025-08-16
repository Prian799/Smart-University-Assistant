package labtask.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import labtask.ui.*;

public class MainFrame extends JFrame {
    private BufferedImage backgroundImage;

    public MainFrame() {
        setTitle("Welcome to Sylhet Metropolitan University");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));

        // Try to load the background image from resources
try {
    URL bgUrl = getClass().getResource("/smu_bg.jpg");
    if (bgUrl == null) {
        System.err.println("Image not found at: /smu_bg.jpg");
    } else {
        backgroundImage = ImageIO.read(bgUrl);
    }
        } catch (IOException | NullPointerException e) {
            System.err.println("Error loading background image: " + e.getMessage());
        }

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        // Main panel with background image
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

                if (backgroundImage != null) {
                    // Scale the image to fill the panel while maintaining aspect ratio
                    double scale = Math.max(
                            (double) getWidth() / backgroundImage.getWidth(),
                            (double) getHeight() / backgroundImage.getHeight());

                    int scaledWidth = (int) (backgroundImage.getWidth() * scale);
                    int scaledHeight = (int) (backgroundImage.getHeight() * scale);

                    // Center the image
                    int x = (getWidth() - scaledWidth) / 2;
                    int y = (getHeight() - scaledHeight) / 2;

                    g2d.drawImage(backgroundImage, x, y, scaledWidth, scaledHeight, null);

                    // Draw a semi-transparent overlay
                    g2d.setColor(new Color(0, 0, 0, 150));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                } else {
                    // Fallback gradient background
                    g2d.setPaint(new GradientPaint(
                            0, 0, new Color(30, 50, 70),
                            0, getHeight(), new Color(20, 40, 60)));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };

        // Content panel for the welcome message and buttons
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        contentPanel.setBorder(new EmptyBorder(50, 50, 50, 50));

        // Welcome title
        JLabel titleLabel = new JLabel("Welcome to Sylhet Metropolitan University");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Our Smart University");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(200, 50));
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.addActionListener(e -> {
            new LoginPanel().setVisible(true);
            dispose();
        });

        // Register button
        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(200, 50));
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerButton.setBackground(new Color(50, 150, 100));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.addActionListener(e -> {
            new RegisterPanel();
            dispose();
        });

        // Add buttons to button panel
        GridBagConstraints buttonGbc = new GridBagConstraints();
        buttonGbc.gridx = 0;
        buttonGbc.gridy = 0;
        buttonGbc.insets = new Insets(0, 0, 0, 10);
        buttonPanel.add(loginButton, buttonGbc);

        buttonGbc.gridx = 1;
        buttonGbc.insets = new Insets(0, 10, 0, 0);
        buttonPanel.add(registerButton, buttonGbc);

        // Add components to the content panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 20, 0);
        contentPanel.add(titleLabel, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 50, 0);
        contentPanel.add(subtitleLabel, gbc);

        gbc.gridy = 2;
        contentPanel.add(buttonPanel, gbc);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}