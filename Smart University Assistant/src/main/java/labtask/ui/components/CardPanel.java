package ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import ui.utils.UIConstants;

/**
 * A panel with rounded corners and shadow effects for a card-like appearance.
 */
public class CardPanel extends JPanel {
    private int radius = UIConstants.CARD_RADIUS;
    private Color backgroundColor = UIConstants.CARD_BACKGROUND;
    private boolean drawShadow = true;
    private int padding = 0;

    /**
     * Creates a new card panel with default styling.
     */
    public CardPanel() {
        setOpaque(false);
        setBackground(backgroundColor);
    }

    /**
     * Creates a new card panel with custom radius.
     * 
     * @param radius The corner radius
     */
    public CardPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
        setBackground(backgroundColor);
    }

    /**
     * Creates a new card panel with custom radius and background color.
     * 
     * @param radius          The corner radius
     * @param backgroundColor The background color
     */
    public CardPanel(int radius, Color backgroundColor) {
        this.radius = radius;
        this.backgroundColor = backgroundColor;
        setOpaque(false);
        setBackground(backgroundColor);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw shadow if enabled
        if (drawShadow) {
            for (int i = 0; i < 4; i++) {
                g2.setColor(new Color(0, 0, 0, 20 - i * 4));
                g2.fill(new RoundRectangle2D.Double(i, i, getWidth() - i * 2, getHeight() - i * 2, radius, radius));
            }
        }

        // Draw background
        g2.setColor(getBackground());
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), radius, radius));

        g2.dispose();
    }

    /**
     * Sets whether to draw a shadow effect.
     * 
     * @param drawShadow True to draw shadow, false otherwise
     */
    public void setDrawShadow(boolean drawShadow) {
        this.drawShadow = drawShadow;
        repaint();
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
     * Sets uniform padding for all sides of the panel.
     * 
     * @param padding The padding size in pixels
     */
    public void setPadding(int padding) {
        this.padding = padding;
        setBorder(new EmptyBorder(padding, padding, padding, padding));
    }

    /**
     * Sets custom padding for each side of the panel.
     * 
     * @param top    The top padding in pixels
     * @param left   The left padding in pixels
     * @param bottom The bottom padding in pixels
     * @param right  The right padding in pixels
     */
    public void setPadding(int top, int left, int bottom, int right) {
        this.padding = Math.max(Math.max(top, left), Math.max(bottom, right));
        setBorder(new EmptyBorder(top, left, bottom, right));
    }

    /**
     * Gets the current padding value.
     * 
     * @return The padding size in pixels
     */
    public int getPadding() {
        return padding;
    }
}