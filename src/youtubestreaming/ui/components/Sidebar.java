package youtubestreaming.ui.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import youtubestreaming.util.Style;

public class Sidebar extends JPanel {

    private List<ModernButton> navButtons = new ArrayList<>();

    public Sidebar(ActionListener navListener) {
        setLayout(new BorderLayout());
        setBackground(Style.COLOR_SURFACE);
        setPreferredSize(new Dimension(250, 0));

        // Logo / Brand
        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BorderLayout());
        brandPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel brand = new JLabel("StreamApp");
        brand.setFont(Style.FONT_HEADER);
        brand.setForeground(Style.COLOR_ACCENT);
        brandPanel.add(brand, BorderLayout.CENTER);

        add(brandPanel, BorderLayout.NORTH);

        // Navigation Options
        JPanel menuPanel = new JPanel();
        menuPanel.setOpaque(false);
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        addNavButton("Home", "NAV_HOME", menuPanel, navListener);
        addNavButton("My Videos", "NAV_VIDEOS", menuPanel, navListener);
        addNavButton("Downloads", "NAV_DOWNLOADS", menuPanel, navListener);
        // Spacer
        menuPanel.add(Box.createVerticalStrut(20));
        addNavButton("Upload", "NAV_UPLOAD", menuPanel, navListener);

        add(menuPanel, BorderLayout.CENTER);

        // Footer (User Profile / Logout)
        JPanel footerPanel = new JPanel();
        footerPanel.setOpaque(false);
        footerPanel.setLayout(new GridLayout(1, 1));
        footerPanel.setBorder(new EmptyBorder(20, 10, 20, 10));

        ModernButton btnLogout = new ModernButton("Logout");
        btnLogout.setActionCommand("LOGOUT");
        btnLogout.addActionListener(navListener);
        footerPanel.add(btnLogout);

        add(footerPanel, BorderLayout.SOUTH);
    }

    private void addNavButton(String text, String command, JPanel parent, ActionListener listener) {
        ModernButton btn = new ModernButton(text);
        btn.setActionCommand(command);
        btn.addActionListener(listener);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        parent.add(btn);
        parent.add(Box.createVerticalStrut(5));
        navButtons.add(btn);
    }
}
