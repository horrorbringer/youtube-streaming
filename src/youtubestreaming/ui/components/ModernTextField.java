package youtubestreaming.ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import youtubestreaming.util.Style;

public class ModernTextField extends JTextField {

    public ModernTextField() {
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setFont(Style.FONT_BODY);
        setForeground(Style.COLOR_TEXT_PRIMARY);
        setCaretColor(Style.COLOR_TEXT_PRIMARY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Background
        g2.setColor(Style.COLOR_SURFACE);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

        // Border
        g2.setColor(Style.COLOR_BORDER);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);

        super.paintComponent(g);
        g2.dispose();
    }
}
