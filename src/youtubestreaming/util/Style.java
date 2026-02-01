package youtubestreaming.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JComponent;

/**
 * Centralized styles for the application to ensure a clean, modern aesthetic.
 */
public class Style {

    // Color Palette (Modern Dark Theme)
    public static final Color COLOR_BACKGROUND = new Color(24, 24, 24); // Deep dark grey
    public static final Color COLOR_SURFACE = new Color(33, 33, 33);    // Slightly lighter for cards/panels
    public static final Color COLOR_ACCENT = new Color(255, 0, 0);     // "Play" Red
    public static final Color COLOR_TEXT_PRIMARY = new Color(255, 255, 255);
    public static final Color COLOR_TEXT_SECONDARY = new Color(170, 170, 170);
    public static final Color COLOR_BORDER = new Color(60, 60, 60);
    public static final Color COLOR_HOVER = new Color(50, 50, 50);

    // Fonts
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);

    // Methods to apply global component styling
    public static void applyFlatStyling(JComponent component) {
        component.setBackground(COLOR_BACKGROUND);
        component.setForeground(COLOR_TEXT_PRIMARY);
        component.setOpaque(true);
    }
    
    // Helper for underlined text (links)
    public static Font getLinkFont(Font original) {
        Map<TextAttribute, Integer> fontAttributes = new HashMap<>();
        fontAttributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        return original.deriveFont(fontAttributes);
    }
}
