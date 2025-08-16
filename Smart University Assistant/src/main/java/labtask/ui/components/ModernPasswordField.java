package ui.components;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.BorderFactory;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import ui.utils.UIConstants;

/**
 * A modern password field with floating label and custom styling.
 */
public class ModernPasswordField extends JPasswordField {
    private String placeholder;
    private boolean focused = false;
    private Color lineColor = UIConstants.SECONDARY_COLOR;
    private Color placeholderColor = UIConstants.TEXT_SECONDARY_COLOR;
    private int animationState = 0; // 0: placeholder at bottom, 1: placeholder at top

    /**
     * Creates a new modern password field with the specified placeholder.
     * 
     * @param placeholder The placeholder text
     */
    public ModernPasswordField(String placeholder) {
        this.placeholder = placeholder;
        setupPasswordField();
    }

    private void setupPasswordField() {
        setOpaque(false);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, lineColor),
                new EmptyBorder(15, 5, 5, 5)));
        setFont(UIConstants.REGULAR_FONT);
        setForeground(UIConstants.TEXT_COLOR);
        setEchoChar('•'); // Use a bullet character for password masking

        addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                focused = true;
                animationState = 1;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                focused = false;
                if (getPassword().length == 0) {
                    animationState = 0;
                }
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Paint background
        g2.setColor(getBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Draw the password field content
        super.paintComponent(g);

        // Draw placeholder or floating label
        FontMetrics fm = g2.getFontMetrics();
        g2.setFont(animationState == 1 ? UIConstants.SMALL_FONT : getFont());

        if (getPassword().length == 0 && animationState == 0 && !focused) {
            g2.setColor(placeholderColor);
            g2.drawString(placeholder, 7, getHeight() / 2 + fm.getAscent() / 2 - 2);
        } else {
            g2.setColor(focused ? lineColor : placeholderColor);
            g2.drawString(placeholder, 7, 12);
        }

        // Draw bottom line with different color when focused
        g2.setColor(focused ? lineColor : UIConstants.TEXT_SECONDARY_COLOR);
        g2.fillRect(0, getHeight() - 1, getWidth(), 1);

        g2.dispose();
    }

    /**
     * Sets the color of the bottom line and floating label when focused.
     * 
     * @param color The line color
     */
    public void setLineColor(Color color) {
        this.lineColor = color;
        repaint();
    }

    /**
     * Sets the color of the placeholder text.
     * 
     * @param color The placeholder color
     */
    public void setPlaceholderColor(Color color) {
        this.placeholderColor = color;
        repaint();
    }
}