import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class DashboardFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel pageTitle;

    private final Color sidebarColor = new Color(31, 41, 55);
    private final Color accentColor = new Color(49, 105, 180);

    public DashboardFrame() {
        setTitle("Admin Dashboard");
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        mainPanel.add(createSidebar(), BorderLayout.WEST);
        mainPanel.add(createContent(), BorderLayout.CENTER);

        setContentPane(mainPanel);
        showPage("Dashboard", "Dashboard");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(sidebarColor);
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CAR RENTAL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 19));
        logo.setBorder(new EmptyBorder(5, 10, 35, 0));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);

        sidebar.add(createNavButton("Dashboard", "Dashboard"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("Users Management", "Users"));
        sidebar.add(Box.createVerticalGlue());

        JButton logout = createNavButton("Logout", "Logout");
        sidebar.add(logout);

        return sidebar;
    }

    private JButton createNavButton(String text, String page) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 13));
        button.setForeground(new Color(225, 231, 239));
        button.setBackground(sidebarColor);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBorder(new EmptyBorder(10, 12, 10, 8));

        button.addActionListener(e -> {
            if (page.equals("Logout")) {
                int answer = JOptionPane.showConfirmDialog(this,
                        "Do you want to log out?", "Logout",
                        JOptionPane.YES_NO_OPTION);
                if (answer == JOptionPane.YES_OPTION) {
                    new LoginFrame().setVisible(true);
                    dispose();
                }
            } else {
                showPage(page, text);
            }
        });
        return button;
    }

    private JPanel createContent() {
        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(new EmptyBorder(25, 30, 30, 30));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 25));
        pageTitle.setForeground(new Color(31, 41, 55));
        content.add(pageTitle, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);

        contentPanel.add(createHomePanel(), "Dashboard");
        contentPanel.add(new UsersPanel(), "Users");

        content.add(contentPanel, BorderLayout.CENTER);
        return content;
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setOpaque(false);

        JLabel welcome = new JLabel(
                "<html><div style='padding:18px'>"
                + "<h2>Welcome, Admin</h2>"
                + "<p style='color:#788496'>Manage your system from one place.</p>"
                + "</div></html>");
        welcome.setOpaque(true);
        welcome.setBackground(Color.WHITE);
        welcome.setBorder(BorderFactory.createLineBorder(new Color(230, 233, 238)));

        JPanel info = new JPanel(new GridLayout(1, 2, 15, 0));
        info.setOpaque(false);
        info.add(createInfoCard("Users", "Manage system users"));
        info.add(createInfoCard("System", "Admin panel is ready"));

        panel.add(welcome, BorderLayout.NORTH);
        panel.add(info, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createInfoCard(String heading, String description) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel title = new JLabel(heading);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(accentColor);

        JLabel text = new JLabel(description);
        text.setFont(new Font("Arial", Font.PLAIN, 13));
        text.setForeground(new Color(110, 120, 135));

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(text);
        return card;
    }

    private void showPage(String page, String title) {
        pageTitle.setText(title);
        cardLayout.show(contentPanel, page);
    }
}
