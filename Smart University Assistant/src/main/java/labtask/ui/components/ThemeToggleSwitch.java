package ui.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.util.ArrayList;
import ui.utils.UIConstants;

/**
 * A custom toggle switch component for theme switching.
 */
public class ThemeToggleSwitch extends JComponent {
    private boolean selected = false;
    private Color selectedColor = UIConstants.ACCENT_COLOR;
    private Color backgroundColor = new Color(220, 220, 220);
    private final ArrayList<ChangeListener> listeners = new ArrayList<>();
    private int thumbPosition = 0;
    private final int padding = 3;

    /**
     * Creates a new theme toggle switch.
     */
    public ThemeToggleSwitch() {
        setPreferredSize(new Dimension(60, 30));
        setMinimumSize(new Dimension(60, 30));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setSelected(!selected);
            }
        });
    }

    /**
     * Sets the selected state of the toggle switch.
     * 
     * @param selected True if selected, false otherwise
     */
    public void setSelected(boolean selected) {
        if (this.selected != selected) {
            this.selected = selected;
            thumbPosition = selected ? getWidth() - getHeight() : 0;
            fireStateChanged();
            repaint();
        }
    }

    /**
     * Returns the selected state of the toggle switch.
     * 
     * @return True if selected, false otherwise
     */
    public boolean isSelected() {
        return selected;
    }

    /**
     * Sets the color when the switch is in the selected state.
     * 
     * @param color The selected color
     */
    public void setSelectedColor(Color color) {
        this.selectedColor = color;
        repaint();
    }

    /**
     * Sets the background color when the switch is in the unselected state.
     * 
     * @param color The background color
     */
    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        repaint();
    }

    /**
     * Adds a change listener to be notified when the switch state changes.
     * 
     * @param listener The change listener
     */
    public void addChangeListener(ChangeListener listener) {
        listeners.add(listener);
    }

    /**
     * Removes a change listener.
     * 
     * @param listener The change listener to remove
     */
    public void removeChangeListener(ChangeListener listener) {
        listeners.remove(listener);
    }

    private void fireStateChanged() {
        ChangeEvent event = new ChangeEvent(this);
        for (ChangeListener listener : listeners) {
            listener.stateChanged(event);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Calculate dimensions
        int width = getWidth();
        int height = getHeight();
        int thumbSize = height - 2 * padding;

        // Draw background track
        g2.setColor(selected ? selectedColor : backgroundColor);
        g2.fillRoundRect(0, 0, width, height, height, height);

        // Draw thumb
        g2.setColor(Color.WHITE);
        g2.fillOval(selected ? width - thumbSize - padding : padding, padding, thumbSize, thumbSize);

        g2.dispose();
    }
}