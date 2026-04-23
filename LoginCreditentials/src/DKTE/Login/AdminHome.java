package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminHome {

    public void showAdminHome(String admin) {
        JFrame frame = new JFrame("Admin Home - " + admin);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        ImageIcon icon = new ImageIcon("intlogo.png");
        frame.setIconImage(icon.getImage());

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        // ===== HEADER =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(58, 123, 213));
        headerPanel.setPreferredSize(new Dimension(800, 80));

        JLabel titleLabel = new JLabel("🏠 Admin Home", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        // ===== CENTER PANEL =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(250, 250, 255));

        JButton createTestBtn = new JButton("🧠 Create Test");
        createTestBtn.setPreferredSize(new Dimension(220, 60));
        createTestBtn.setBackground(new Color(58, 123, 213));
        createTestBtn.setForeground(Color.WHITE);
        createTestBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        createTestBtn.setFocusPainted(false);
        createTestBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        createTestBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect for create test
        createTestBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                createTestBtn.setBackground(new Color(33, 97, 208));
            }

            public void mouseExited(MouseEvent e) {
                createTestBtn.setBackground(new Color(58, 123, 213));
            }
        });

        // Add Create Test button at center
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(createTestBtn, gbc);

        // ===== FOOTER PANEL =====
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(245, 247, 250));
        footerPanel.setPreferredSize(new Dimension(800, 70));

        JButton logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setPreferredSize(new Dimension(120, 40));
        logoutBtn.setBackground(new Color(220, 53, 69));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect for logout
        logoutBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                logoutBtn.setBackground(new Color(200, 35, 51));
            }

            public void mouseExited(MouseEvent e) {
                logoutBtn.setBackground(new Color(220, 53, 69));
            }
        });

        // Place logout button at bottom-left
        JPanel leftFooter = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        leftFooter.setBackground(new Color(245, 247, 250));
        leftFooter.add(logoutBtn);
        footerPanel.add(leftFooter, BorderLayout.WEST);

        // ===== ADD COMPONENTS =====
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        // ===== BUTTON ACTIONS =====
        createTestBtn.addActionListener(e -> {
            frame.dispose();
            new CreateTest().showCreateTest(admin);
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            new AdminLogin().showAdminLoginPage();
        });

        frame.setContentPane(mainPanel);
        frame.setVisible(true);
    }
}
