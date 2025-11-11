/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rubicgame;

import java.awt.*;
import javax.swing.*;


/**
 *
 * @author alshamiri
 */
public class RubicGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        new Frame();
    }
    
}
class Frame extends JFrame {
    
    private GamePanel gamePanel;
    private String currentUser = "Guest";

    public Frame() {
        setTitle("Rubik's Clock Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        gamePanel = new GamePanel();
        gamePanel.setCurrentUser(currentUser);

        setJMenuBar(createMenuBar());
        add(gamePanel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(40, 40, 60));
        menuBar.setForeground(Color.WHITE);

        // HELP MENU
        JMenu helpMenu = createHelpMenu();
        
        // USER MENU
        JMenu userMenu = createUserMenu();

        menuBar.add(helpMenu);
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(userMenu);

        return menuBar;
    }

    private JMenu createHelpMenu() {
        JMenu helpMenu = new JMenu("ℹ️ HELP");
        helpMenu.setFont(new Font("Arial", Font.BOLD, 14));
        helpMenu.setForeground(new Color(100, 200, 255));

        JMenuItem howToPlayItem = new JMenuItem("How to Play");
        howToPlayItem.setFont(new Font("Arial", Font.PLAIN, 12));
        howToPlayItem.addActionListener(e -> showHowToPlay());

        JMenuItem gameRulesItem = new JMenuItem("Game Rules");
        gameRulesItem.setFont(new Font("Arial", Font.PLAIN, 12));
        gameRulesItem.addActionListener(e -> showGameRules());

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.setFont(new Font("Arial", Font.PLAIN, 12));
        aboutItem.addActionListener(e -> showAbout());

        helpMenu.add(howToPlayItem);
        helpMenu.addSeparator();
        helpMenu.add(gameRulesItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);

        return helpMenu;
    }

    private JMenu createUserMenu() {
        JMenu userMenu = new JMenu("👤 USER");
        userMenu.setFont(new Font("Arial", Font.BOLD, 14));
        userMenu.setForeground(new Color(255, 200, 0));

        JMenuItem loginItem = new JMenuItem("Login / Change User");
        loginItem.setFont(new Font("Arial", Font.PLAIN, 12));
        loginItem.addActionListener(e -> showLoginDialog());

        JMenuItem profileItem = new JMenuItem("View Profile");
        profileItem.setFont(new Font("Arial", Font.PLAIN, 12));
        profileItem.addActionListener(e -> showProfile());

        JMenuItem settingsItem = new JMenuItem("Settings");
        settingsItem.setFont(new Font("Arial", Font.PLAIN, 12));
        settingsItem.addActionListener(e -> showSettings());

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setFont(new Font("Arial", Font.PLAIN, 12));
        exitItem.addActionListener(e -> System.exit(0));

        userMenu.add(loginItem);
        userMenu.addSeparator();
        userMenu.add(profileItem);
        userMenu.addSeparator();
        userMenu.add(settingsItem);
        userMenu.addSeparator();
        userMenu.add(exitItem);

        return userMenu;
    }

    private void showHowToPlay() {
        String message = """
            🎮 HOW TO PLAY
            
            OBJECTIVE:
            Rotate all clock hands to point at 12 o'clock.
            
            CONTROLS:
            • Click the cyan buttons (●) to rotate adjacent clocks
            • Use the colored toggle buttons (TL, TR, BL, BR) to control which regions are affected
            
            PIN BUTTONS (Toggles):
            • TL (Top-Left): Controls top-left region
            • TR (Top-Right): Controls top-right region
            • BL (Bottom-Left): Controls bottom-left region
            • BR (Bottom-Right): Controls bottom-right region
            
            STRATEGY:
            • When a pin is pressed, its region is active
            • When multiple pins are pressed, multiple regions can be affected
            • The center clock (middle) always participates when any pin is active
            • Use the pins strategically to control which clocks rotate
            
            COUNTER:
            • Tracks the number of moves you've made
            • Try to solve it with the fewest moves!
            """;

        JOptionPane.showMessageDialog(this, message, "How to Play", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showGameRules() {
        String message = """
            ⚙️ GAME RULES
            
            1. OBJECTIVE
               Get all 9 clocks pointing to 12 o'clock
            
            2. MOVEMENT
               • Each clock can be rotated by clicking controller buttons
               • Each click rotates a clock by 1 hour forward (clockwise)
               • You cannot rotate backwards
            
            3. PIN MECHANICS
               • 4 pins control which regions are active
               • When pins are combined, regions are connected
               • The center clock is shared by all 4 regions
            
            4. PUZZLE LAYOUT
               • 9 clocks arranged in a 5x5 grid (with empty spaces)
               • 4 controllers positioned between clocks
               • 4 region pins at the bottom
            
            5. WIN CONDITION
               All 9 clocks must point to 12 o'clock (straight up)
               The game will congratulate you and show your move count!
            
            6. RESTART
               Click the RESET button to scramble clocks and start over
            """;

        JOptionPane.showMessageDialog(this, message, "Game Rules", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showAbout() {
        String message = """
            ℹ️ ABOUT RUBIK'S CLOCK
            
            Version: 1.0
            Developer: Inspired by the classic Rubik's Clock puzzle
            
            This is a digital adaptation of the iconic puzzle game
            where you must synchronize all clock hands to the same time.
            
            It's a great brain teaser that combines logic, strategy,
            and pattern recognition!
            
            Good luck and have fun! ⏰
            """;

        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showLoginDialog() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JTextField userField = new JTextField(currentUser, 15);
        userField.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JPasswordField passField = new JPasswordField(15);
        passField.setFont(new Font("Arial", Font.PLAIN, 12));

        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Login",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());

            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username cannot be empty!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else if (password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Password cannot be empty!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                currentUser = username;
                gamePanel.setCurrentUser(currentUser);
                JOptionPane.showMessageDialog(this, "Welcome, " + currentUser + "!",
                        "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void showProfile() {
        String message = "👤 USER PROFILE\n\n" +
                "Username: " + currentUser + "\n" +
                "Status: Active\n" +
                "Games Played: Many!\n\n" +
                "Keep improving your puzzle-solving skills!";

        JOptionPane.showMessageDialog(this, message, "Profile", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showSettings() {
        String message = """
            ⚙️ SETTINGS
            
            Current Settings:
            • Difficulty: Standard
            • Sound: Enabled
            • Dark Mode: On
            
            Settings can be customized in future updates!
            """;

        JOptionPane.showMessageDialog(this, message, "Settings", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Frame());
    }

    
}