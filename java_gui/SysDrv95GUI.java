import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class SysDrv95GUI extends JFrame {
    private JPanel desktop;
    private JPanel taskbar;
    private JButton startButton;
    private JButton homeTab;
    private JButton aboutTab;
    private JButton secretTab;
    private JButton logOutButton;
    private JPopupMenu startMenu;
    private JPanel centerPanel;

    public SysDrv95GUI() {
        setTitle("sys_drv.95");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Target window size 800x600
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Set Windows 95 colors
        getContentPane().setBackground(new Color(0x00, 0x80, 0x80)); // Teal background

        // Create desktop panel
        desktop = new JPanel();
        desktop.setLayout(null);
        desktop.setBackground(new Color(0x00, 0x80, 0x80));
        add(desktop, BorderLayout.CENTER);

        // Create taskbar
        createTaskbar();

        // Create start menu
        createStartMenu();

        // Create desktop icons
        createDesktopIcons();

        // Create center content panel
        createCenterPanel();

        setVisible(true);
    }

    private void createTaskbar() {
        taskbar = new JPanel();
        taskbar.setLayout(new FlowLayout(FlowLayout.LEFT));
        taskbar.setPreferredSize(new Dimension(getWidth(), 50));
        taskbar.setBackground(new Color(0xC0, 0xC0, 0xC0));
        taskbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder()));

        // Start button
        startButton = new JButton("START");
        startButton.setFont(new Font("Dialog", Font.BOLD, 18));
        startButton.setPreferredSize(new Dimension(100, 36));
        startButton.setBackground(new Color(0xC0, 0xC0, 0xC0));
        startButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder()));
        startButton.addActionListener(e -> showStartMenu());
        taskbar.add(startButton);

        // Tabs
        homeTab = createTabButton("HOME");
        aboutTab = createTabButton("About the Site");
        secretTab = createTabButton("Secret!");

        taskbar.add(homeTab);
        taskbar.add(aboutTab);
        taskbar.add(secretTab);

        // Spacer
        taskbar.add(Box.createHorizontalGlue());

        // Systray
        logOutButton = new JButton("Log Out");
        logOutButton.setFont(new Font("Dialog", Font.BOLD, 14));
        logOutButton.setPreferredSize(new Dimension(120, 36));
        logOutButton.setBackground(new Color(0xC0, 0xC0, 0xC0));
        logOutButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder()));
        logOutButton.addActionListener(e -> System.exit(0));
        taskbar.add(logOutButton);

        add(taskbar, BorderLayout.SOUTH);
    }

    private JButton createTabButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Dialog", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(180, 36));
        button.setBackground(new Color(0xC0, 0xC0, 0xC0));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder()));
        return button;
    }

    private void createStartMenu() {
        startMenu = new JPopupMenu();

        // USC Website
        JMenuItem uscItem = new JMenuItem("USC Website");
        uscItem.addActionListener(e -> openURL("https://www.youtube.com/watch?v=Ll7PA0dtpW0"));
        startMenu.add(uscItem);

        // Inspiration Board
        JMenuItem inspoItem = new JMenuItem("Inspiration Board");
        inspoItem.addActionListener(e -> openURL("https://pin.it/7sbcQHQic"));
        startMenu.add(inspoItem);

        // Portfolios submenu
        JMenu portfoliosMenu = new JMenu("Portfolios");
        for (int i = 1; i <= 6; i++) {
            JMenuItem portItem = new JMenuItem("Portfolio " + i);
            final int portNum = i;
            portItem.addActionListener(e -> openPDF("portfolios/portfolio" + portNum + ".pdf"));
            portfoliosMenu.add(portItem);
        }
        startMenu.add(portfoliosMenu);

        // HTML, CSS, JS submenu
        JMenu codeMenu = new JMenu("HTML, CSS, JS");
        codeMenu.add(new JMenuItem("HTML"));
        codeMenu.add(new JMenuItem("CSS"));
        codeMenu.add(new JMenuItem("JS"));
        startMenu.add(codeMenu);

        // Project Requisites submenu
        JMenu reqMenu = new JMenu("Project Requisites");
        for (int i = 1; i <= 3; i++) {
            JMenuItem reqItem = new JMenuItem("Requisite " + i);
            final int reqNum = i;
            reqItem.addActionListener(e -> openPDF("project_requisites/req" + reqNum + ".pdf"));
            reqMenu.add(reqItem);
        }
        startMenu.add(reqMenu);
    }

    private void showStartMenu() {
        startMenu.show(startButton, 0, -startMenu.getPreferredSize().height);
    }

    private void createDesktopIcons() {
        int iconStartX = 20;
        int iconStartY = 80;
        int iconSpacingY = 100;

        // Solitaire icon
        createDesktopIcon("Solitaire", iconStartX, iconStartY, e -> launchSolitaire());

        // Other icons (placeholders for now)
        createDesktopIcon("Music Player", iconStartX, iconStartY + iconSpacingY, e -> launchMusicPlayer());
        createDesktopIcon("Chess", iconStartX, iconStartY + 2 * iconSpacingY, e -> launchChess());
        createDesktopIcon("Media Player", iconStartX, iconStartY + 3 * iconSpacingY, e -> launchMediaPlayer());
    }

    private void createDesktopIcon(String text, int x, int y, ActionListener listener) {
        JButton icon = new JButton();
        icon.setBounds(x, y, 60, 60);
        icon.setOpaque(true);
        icon.setBackground(Color.RED);
        icon.setBorderPainted(true);
        icon.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        icon.addActionListener(listener);

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setBounds(x, y + 60, 100, 20);
        label.setFont(new Font("Dialog", Font.BOLD, 12));
        label.setForeground(Color.RED);

        desktop.add(icon);
        desktop.add(label);
    }

    private void createCenterPanel() {
        centerPanel = new JPanel();
        // Center area adjusted for 800x600 window
        centerPanel.setBounds(150, 80, 620, 430);
        centerPanel.setBackground(new Color(0xC0, 0xC0, 0xC0));
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder()));

        // Header
        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(620, 24));
        header.setBackground(new Color(0x00, 0x00, 0x80));
        header.add(new JLabel("Internet Explorer"));

        // Content area
        JTextArea content = new JTextArea(
                "Welcome to sys_drv.95\n\nClick on desktop icons or start menu items to explore.");
        content.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(content);

        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(header, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        desktop.add(centerPanel);
    }

    private void createMusicPanel() {
        // music panel removed – external music player app should be used instead
    }

    private void launchSolitaire() {
        // Launch the Solitaire game
        SwingUtilities.invokeLater(() -> {
            try {
                Solitaire.main(new String[] {});
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error launching Solitaire: " + e.getMessage());
            }
        });
    }

    private void launchMusicPlayer() {
        // Launch the external music_player project via its run script
        try {
            String basePath = new File(".").getCanonicalPath();
            File musicPlayerDir = new File(basePath, "../music_player");
            File script = new File(musicPlayerDir, "run_music_player.bat");

            if (!script.exists()) {
                throw new IllegalStateException("run_music_player.bat not found in music_player folder.");
            }

            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "start", "", script.getName());
            pb.directory(musicPlayerDir);
            pb.start();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not launch external Music Player application.\n" + ex.getMessage(),
                    "Music Player Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void launchChess() {
        JOptionPane.showMessageDialog(this, "Chess - Feature not implemented yet");
    }

    private void launchMediaPlayer() {
        JOptionPane.showMessageDialog(this, "Media Player - Feature not implemented yet");
    }

    private void openPDF(String pdfPath) {
        try {
            File pdfFile = new File("final project assets/" + pdfPath);
            if (pdfFile.exists()) {
                Desktop.getDesktop().open(pdfFile);
            } else {
                JOptionPane.showMessageDialog(this, "PDF file not found: " + pdfPath);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error opening PDF: " + e.getMessage());
        }
    }

    private void openURL(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (IOException | URISyntaxException e) {
            JOptionPane.showMessageDialog(this, "Error opening URL: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("SysDrv95 GUI starting...");
        SwingUtilities.invokeLater(() -> new SysDrv95GUI());
    }
}