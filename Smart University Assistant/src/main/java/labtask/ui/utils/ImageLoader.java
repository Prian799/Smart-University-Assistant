package ui.utils;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 * Utility class for loading and manipulating images.
 */
public class ImageLoader {

    /**
     * Loads an image from the resources folder.
     * 
     * @param path The path to the image in the resources folder
     * @return The loaded image as an ImageIcon, or null if the image could not be
     *         loaded
     */
    public static ImageIcon loadIcon(String path) {
        try {
            InputStream is = ImageLoader.class.getResourceAsStream(path);
            if (is != null) {
                return new ImageIcon(ImageIO.read(is));
            }
        } catch (IOException e) {
            System.err.println("Error loading image: " + path);
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Loads an image from the resources folder and resizes it.
     * 
     * @param path   The path to the image in the resources folder
     * @param width  The desired width
     * @param height The desired height
     * @return The loaded and resized image as an ImageIcon, or null if the image
     *         could not be loaded
     */
    public static ImageIcon loadIcon(String path, int width, int height) {
        ImageIcon icon = loadIcon(path);
        if (icon != null) {
            return new ImageIcon(icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH));
        }
        return null;
    }

    /**
     * Creates an overlay effect on an image with a specified color and opacity.
     * 
     * @param image   The original image
     * @param color   The overlay color
     * @param opacity The opacity of the overlay (0.0f - 1.0f)
     * @return The image with the overlay applied
     */
    public static BufferedImage createOverlay(BufferedImage image, Color color, float opacity) {
        BufferedImage overlay = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = overlay.createGraphics();

        // Draw the original image
        g2d.drawImage(image, 0, 0, null);

        // Apply the overlay
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));
        g2d.setColor(color);
        g2d.fillRect(0, 0, image.getWidth(), image.getHeight());

        g2d.dispose();
        return overlay;
    }

    /**
     * Creates a rounded version of an image.
     * 
     * @param image        The original image
     * @param cornerRadius The radius of the rounded corners
     * @return The rounded image
     */
    public static BufferedImage createRoundedImage(BufferedImage image, int cornerRadius) {
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage output = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = output.createGraphics();

        // Higher quality rendering
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Create rounded rectangle
        g2.setClip(new java.awt.geom.RoundRectangle2D.Float(0, 0, width, height, cornerRadius, cornerRadius));
        g2.drawImage(image, 0, 0, null);

        g2.dispose();
        return output;
    }
}