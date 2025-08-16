package ui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import ui.utils.UIConstants;

/**
 * Custom button with rounded corners, gradient background, and hover effects.
 */
public class RoundedButton extends JButton {
    private Color gradientStart = UIConstants.GRADIENT_START;
    private Color gradientEnd = UIConstants.GRADIENT_END;
    private Color textColor = Color.WHITE;
    private boolean isHovered = false;
    private int radius = UIConstants.BUTTON_RADIUS;

    /**
     * Creates a new rounded button with default styling.
     * 
     * @param text The button text
     */
    public RoundedButton(String text) {
        super(text);
        setupButton();
    }

    /**
     * Creates a new rounded button with custom colors.
     * 
     * @param text          The button text
     * @param gradientStart The start color for the gradient
     * @param gradientEnd   The end color for the gradient
     */
    public RoundedButton(String text, Color gradientStart, Color gradientEnd) {
        super(text);
        this.gradientStart = gradientStart;
        this.gradientEnd = gradientEnd;
        setupButton();
    }

    private void setupButton() {
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setFont(UIConstants.REGULAR_FONT);
        setForeground(textColor);
        setPreferredSize(new Dimension(150, 40));

        // Add hover effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Add ripple effect or pressed state here
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Adjust colors for hover state
        Color startColor = isHovered ? gradientStart.brighter() : gradientStart;
        Color endColor = isHovered ? gradientEnd.brighter() : gradientEnd;

        // Create gradient paint
        GradientPaint gp = new GradientPaint(
                0, 0, startColor,
                0, getHeight(), endColor);

        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Draw text
        g2.setColor(textColor);
        g2.setFont(getFont());

        // Center text
        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(getText());
        int textHeight = fm.getHeight();

        g2.drawString(getText(),
                (getWidth() - textWidth) / 2,
                (getHeight() - textHeight) / 2 + fm.getAscent());

        g2.dispose();
    }

    /**
     * Sets the radius for the rounded corners.
     * 
     * @param radius The corner radius
     */
    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    /**
     * Sets the gradient colors for the button.
     * 
     * @param start The start color
     * @param end   The end color
     */
    public void setGradientColors(Color start, Color end) {
        this.gradientStart = start;
        this.gradientEnd = end;
        repaint();
    }

    /**
     * Sets the text color for the button.
     * 
     * @param color The text color
     */
    public void setTextColor(Color color) {
        this.textColor = color;
        repaint();
    }
}