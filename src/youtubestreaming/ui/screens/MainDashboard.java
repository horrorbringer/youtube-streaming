package youtubestreaming.ui.screens;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JLabel;
import javax.swing.JPanel;
import youtubestreaming.ui.components.Sidebar;
import youtubestreaming.util.Style;

public class MainDashboard extends JPanel {

    private CardLayout contentLayout;
    private JPanel contentPanel;
    private Sidebar sidebar;
    private ActionListener logoutListener;

    public MainDashboard(ActionListener logoutListener) {
        this.logoutListener = logoutListener;
        setLayout(new BorderLayout());
        setBackground(Style.COLOR_BACKGROUND);

        // Sidebar Navigation
        sidebar = new Sidebar(e -> handleNavigation(e));
        add(sidebar, BorderLayout.WEST);

        // Content Area
        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        contentPanel.setBackground(Style.COLOR_BACKGROUND);
        add(contentPanel, BorderLayout.CENTER);

        // Add Screens
        contentPanel.add(createPlaceholderScreen("Home - Trending Videos"), "NAV_HOME");
        contentPanel.add(createPlaceholderScreen("My Videos"), "NAV_VIDEOS");
        contentPanel.add(createPlaceholderScreen("Downloads Library"), "NAV_DOWNLOADS");
        contentPanel.add(createPlaceholderScreen("Upload Video"), "NAV_UPLOAD");

        // Show Home by default
        contentLayout.show(contentPanel, "NAV_HOME");
    }

    private void handleNavigation(ActionEvent e) {
        String cmd = e.getActionCommand();
        if ("LOGOUT".equals(cmd)) {
            if (logoutListener != null) {
                logoutListener.actionPerformed(e);
            }
        } else {
            contentLayout.show(contentPanel, cmd);
        }
    }

    private JPanel createPlaceholderScreen(String title) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Style.COLOR_BACKGROUND);

        JLabel lbl = new JLabel(title, JLabel.CENTER);
        lbl.setFont(Style.FONT_HEADER);
        lbl.setForeground(Style.COLOR_TEXT_SECONDARY);
        p.add(lbl, BorderLayout.CENTER);

        return p;
    }
}
