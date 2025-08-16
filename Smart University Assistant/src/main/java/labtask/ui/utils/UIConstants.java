package ui.utils;

import java.awt.Color;
import java.awt.Font;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Constants for UI components to maintain a consistent look and feel.
 */
public class UIConstants {
        // Color scheme
        public static final Color PRIMARY_COLOR = new Color(44, 62, 80); // #2C3E50 - Dark blue
        public static final Color SECONDARY_COLOR = new Color(52, 152, 219); // #3498DB - Light blue
        public static final Color ACCENT_COLOR = new Color(26, 188, 156); // #1ABC9C - Teal
        public static final Color WARNING_COLOR = new Color(231, 76, 60); // #E74C3C - Red
        public static final Color BACKGROUND_COLOR = new Color(255, 255, 255); // #FFFFFF - White
        public static final Color CARD_BACKGROUND = new Color(245, 245, 245); // #F5F5F5 - Light gray
        public static final Color TEXT_COLOR = new Color(44, 62, 80); // #2C3E50 - Dark blue
        public static final Color TEXT_SECONDARY_COLOR = new Color(127, 140, 141); // #7F8C8D - Gray

        // Gradients
        public static final Color GRADIENT_START = new Color(52, 152, 219); // #3498DB - Light blue
        public static final Color GRADIENT_END = new Color(41, 128, 185); // #2980B9 - Darker blue

        // Fonts
        public static final String FONT_FAMILY = "Segoe UI";
        public static final Font TITLE_FONT = new Font(FONT_FAMILY, Font.BOLD, 24);
        public static final Font SUBTITLE_FONT = new Font(FONT_FAMILY, Font.BOLD, 18);
        public static final Font REGULAR_FONT = new Font(FONT_FAMILY, Font.PLAIN, 14);
        public static final Font SMALL_FONT = new Font(FONT_FAMILY, Font.PLAIN, 12);
        public static final Font SMALL_BOLD_FONT = new Font(FONT_FAMILY, Font.BOLD, 12);

        // Borders
        public static final Border ROUNDED_BORDER = new LineBorder(SECONDARY_COLOR, 1, true);
        public static final Border BUTTON_BORDER = new CompoundBorder(
                        new LineBorder(SECONDARY_COLOR, 1, true),
                        new EmptyBorder(8, 15, 8, 15));
        public static final Border CARD_BORDER = new CompoundBorder(
                        new LineBorder(new Color(230, 230, 230), 1, true),
                        new EmptyBorder(15, 15, 15, 15));

        // Dimensions
        public static final int BUTTON_RADIUS = 10;
        public static final int CARD_RADIUS = 15;
        public static final int FIELD_RADIUS = 5;

        // Padding
        public static final int PADDING_SMALL = 5;
        public static final int PADDING_MEDIUM = 10;
        public static final int PADDING_LARGE = 20;

        // Animation
        public static final int ANIMATION_DURATION = 200; // milliseconds
}