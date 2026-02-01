package youtubestreaming.ui.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import youtubestreaming.util.Style;

public class ModernButton extends JButton {

    private boolean isHovered = false;
    private boolean isPrimary = false;

    public ModernButton(String text) {
        this(text, false);
    }

    public ModernButton(String text, boolean isPrimary) {
        super(text);
        this.isPrimary = isPrimary;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setForeground(Style.COLOR_TEXT_PRIMARY);
        setFont(Style.FONT_BUTTON);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(new EmptyBorder(10, 20, 10, 20));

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
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isPrimary) {
            if (isHovered) {
                g2.setColor(Style.COLOR_ACCENT.brighter());
            } else {
                g2.setColor(Style.COLOR_ACCENT);
            }
        } else {
            if (isHovered) {
                g2.setColor(Style.COLOR_HOVER); // Dark Gray Hover
            } else {
                g2.setColor(Style.COLOR_SURFACE); // Dark Gray
            }
        }

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

        super.paintComponent(g);
        g2.dispose();
    }
}
