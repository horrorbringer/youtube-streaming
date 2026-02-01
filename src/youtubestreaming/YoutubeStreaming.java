package youtubestreaming;

import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import youtubestreaming.ui.screens.LoginPanel;
import youtubestreaming.ui.screens.MainDashboard;
import youtubestreaming.util.Style;

public class YoutubeStreaming {

    private JFrame mainFrame;
    private JPanel mainContainer;
    private CardLayout cardLayout;

    public void start() {
        // Setup simple FlatLaf-like aesthetics using standard Swing logic in Style.java
        // Note: For a true modern feel, we're relying on our custom components
        // and Style constants, skipping heavy system LF for consistency across
        // platforms.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            mainFrame = new JFrame("StreamApp");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(1280, 800);
            mainFrame.setMinimumSize(new Dimension(800, 600));
            mainFrame.setLocationRelativeTo(null);

            // Container for switching scenes
            cardLayout = new CardLayout();
            mainContainer = new JPanel(cardLayout);
            mainContainer.setBackground(Style.COLOR_BACKGROUND);

            // Initialize Screens
            LoginPanel loginPanel = new LoginPanel(e -> login());
            MainDashboard dashboard = new MainDashboard(e -> logout());

            mainContainer.add(loginPanel, "LOGIN");
            mainContainer.add(dashboard, "DASHBOARD");

            mainFrame.add(mainContainer);
            mainFrame.setVisible(true);
        });
    }

    private void login() {
        // TODO: Validate credentials
        cardLayout.show(mainContainer, "DASHBOARD");
    }

    private void logout() {
        cardLayout.show(mainContainer, "LOGIN");
    }

    public static void main(String[] args) {
        new YoutubeStreaming().start();
    }
}
