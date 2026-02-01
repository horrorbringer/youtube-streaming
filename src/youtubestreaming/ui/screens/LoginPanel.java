package youtubestreaming.ui.screens;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.JLabel;
import javax.swing.JPanel;
import youtubestreaming.ui.components.ModernButton;
import youtubestreaming.ui.components.ModernPasswordField;
import youtubestreaming.ui.components.ModernTextField;
import youtubestreaming.util.Style;

public class LoginPanel extends JPanel {

    private ModernTextField taskUsername;
    private ModernPasswordField taskPassword;
    private ModernButton btnLogin;

    public LoginPanel(ActionListener loginAction) {
        setLayout(new GridBagLayout());
        setBackground(Style.COLOR_BACKGROUND);

        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(Style.COLOR_BACKGROUND); // Blend with background or make it slightly lighter?
                                                    // Let's keep it clean, maybe just labels and fields.

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Title
        JLabel lblTitle = new JLabel("StreamApp", JLabel.CENTER);
        lblTitle.setFont(Style.FONT_HEADER);
        lblTitle.setForeground(Style.COLOR_TEXT_PRIMARY);
        card.add(lblTitle, gbc);

        // Subtitle
        gbc.gridy++;
        JLabel lblSubtitle = new JLabel("Sign in to continue", JLabel.CENTER);
        lblSubtitle.setFont(Style.FONT_BODY);
        lblSubtitle.setForeground(Style.COLOR_TEXT_SECONDARY);
        card.add(lblSubtitle, gbc);

        // Username
        gbc.gridy++;
        gbc.insets = new Insets(20, 10, 5, 10);
        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(Style.FONT_SMALL);
        lblUser.setForeground(Style.COLOR_TEXT_SECONDARY);
        card.add(lblUser, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 10, 10, 10);
        taskUsername = new ModernTextField();
        taskUsername.setPreferredSize(new Dimension(300, 40));
        card.add(taskUsername, gbc);

        // Password
        gbc.gridy++;
        gbc.insets = new Insets(10, 10, 5, 10);
        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(Style.FONT_SMALL);
        lblPass.setForeground(Style.COLOR_TEXT_SECONDARY);
        card.add(lblPass, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 10, 20, 10);
        taskPassword = new ModernPasswordField();
        taskPassword.setPreferredSize(new Dimension(300, 40));
        card.add(taskPassword, gbc);

        // Login Button
        gbc.gridy++;
        btnLogin = new ModernButton("LOGIN", true);
        btnLogin.setPreferredSize(new Dimension(300, 45));
        btnLogin.addActionListener(loginAction);
        card.add(btnLogin, gbc);

        // Add card to main panel (centered)
        add(card);
    }

    public String getUsername() {
        return taskUsername.getText();
    }

    public String getPassword() {
        return new String(taskPassword.getPassword());
    }
}
