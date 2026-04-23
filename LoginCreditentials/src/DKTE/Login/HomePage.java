package DKTE.Login;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    private int studentId;
    private String studentName;
    private JButton createProfileBtn, updateProfileBtn, deleteProfileBtn;
    private ProfilePanel profilePanel;

    public HomePage(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;

        setTitle("Student Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        initializeUI();
        setVisible(true);
    }

    private void initializeUI() {
        // ===== Header =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(34, 45, 65));
        header.setPreferredSize(new Dimension(getWidth(), 70));

        JLabel logo = new JLabel("INTERVUE", SwingConstants.LEFT);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        header.add(logo, BorderLayout.WEST);

        JLabel nameLabel = new JLabel(studentName, SwingConstants.CENTER);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        header.add(nameLabel, BorderLayout.CENTER);

        JPanel headerButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        headerButtons.setBackground(new Color(34, 45, 65));

        JButton testAvailableBtn = new JButton("Test Available");
        JButton viewHistoryBtn = new JButton("View History");
        JButton logoutBtn = new JButton("Logout");

        styleHeaderButton(testAvailableBtn, new Color(58, 123, 213));
        styleHeaderButton(viewHistoryBtn, new Color(0, 153, 76));
        styleHeaderButton(logoutBtn, new Color(220, 53, 69));

        headerButtons.add(testAvailableBtn);
        headerButtons.add(viewHistoryBtn);
        headerButtons.add(logoutBtn);

        header.add(headerButtons, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ===== Sidebar =====
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(245, 245, 245));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));

        createProfileBtn = createSidebarButton("Create Profile", new Color(58, 123, 213));
        updateProfileBtn = createSidebarButton("Update Profile", new Color(0, 153, 76));
        deleteProfileBtn = createSidebarButton("Delete Profile", new Color(220, 53, 69));

        // Initially disable update and delete buttons
        updateProfileBtn.setEnabled(false);
        deleteProfileBtn.setEnabled(false);

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(createProfileBtn);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(updateProfileBtn);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(deleteProfileBtn);
        sidebar.add(Box.createVerticalGlue());

        // ===== Main Content =====
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BorderLayout());
        mainContent.setBackground(Color.WHITE);
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        profilePanel = new ProfilePanel(studentId, this); 
        mainContent.add(profilePanel, BorderLayout.CENTER);

        // Use JSplitPane to split sidebar and main content
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, sidebar, mainContent);
        splitPane.setDividerLocation(220);
        splitPane.setDividerSize(2);
        splitPane.setOneTouchExpandable(false);
        add(splitPane, BorderLayout.CENTER);

        // ===== Button Actions =====
        logoutBtn.addActionListener(e -> {
            dispose();
            new SignIn().showLoginPage();
        });

        createProfileBtn.addActionListener(e -> {
            profilePanel.createNewProfile();
        });

        updateProfileBtn.addActionListener(e -> profilePanel.setEditable(true));

        deleteProfileBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete your profile?", 
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                profilePanel.deleteProfile();
            }
        });

        testAvailableBtn.addActionListener(e -> {
            new AvailableTest(studentId, studentName);
        });
        
        viewHistoryBtn.addActionListener(e -> {
            new TestHistory(studentId, studentName);
            dispose();
        });
    }

    // Callback methods for ProfilePanel to update button states
    public void onProfileSaved() {
        createProfileBtn.setEnabled(false);
        updateProfileBtn.setEnabled(true);
        deleteProfileBtn.setEnabled(true);
    }

    public void onProfileDeleted() {
        createProfileBtn.setEnabled(true);
        updateProfileBtn.setEnabled(false);
        deleteProfileBtn.setEnabled(false);
    }

    public void onProfileExists() {
        createProfileBtn.setEnabled(false);
        updateProfileBtn.setEnabled(true);
        deleteProfileBtn.setEnabled(true);
    }

    public void onNoProfile() {
        createProfileBtn.setEnabled(true);
        updateProfileBtn.setEnabled(false);
        deleteProfileBtn.setEnabled(false);
    }

    private void styleHeaderButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(MouseEvent evt) { 
                if (btn.isEnabled()) {
                    btn.setBackground(bg.darker()); 
                }
            }
            public void mouseExited(MouseEvent evt) { 
                if (btn.isEnabled()) {
                    btn.setBackground(bg); 
                }
            }
        });
    }

    private JButton createSidebarButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(180, 50));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) { 
                if (btn.isEnabled()) {
                    btn.setBackground(bg.darker()); 
                }
            }
            public void mouseExited(MouseEvent evt) { 
                if (btn.isEnabled()) {
                    btn.setBackground(bg); 
                }
            }
        });
        return btn;
    }
}