package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AvailableTest extends JFrame {

    private String studentName;
    private int studentId; // Logged-in student

    public AvailableTest(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;

        setTitle("Available Tests: " + studentName);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 20, 20));
        getContentPane().setBackground(Color.WHITE);

        // Welcome label
        JLabel welcome = new JLabel("Welcome, " + studentName, SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcome.setForeground(new Color(45, 45, 45));
        add(welcome);

        // Buttons
        JButton aptitudeBtn = createButton("Aptitude Test", new Color(58, 123, 213), Color.WHITE);
        JButton technicalBtn = createButton("Technical Test", new Color(0, 153, 76), Color.WHITE);
        JButton historyBtn = createButton("View Test History", new Color(128, 0, 128), Color.WHITE);

        add(aptitudeBtn);
        add(technicalBtn);
        add(historyBtn);

        // Aptitude Test button action
        aptitudeBtn.addActionListener(e -> {
            if (isTestAvailable(3)) { // Aptitude test = testId 1
                this.dispose();
                new TestPage(studentId, studentName, 3);
            } else {
                JOptionPane.showMessageDialog(this, "Aptitude Test is not available.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Initially disable Technical Test button
        technicalBtn.setEnabled(false);
        checkTechnicalEligibility(technicalBtn);

        // Technical Test button action
        technicalBtn.addActionListener(e -> {
            if (isTestAvailable(4)) { // Technical test = testId 2
                this.dispose();
                new TestPage(studentId, studentName, 4);
            } else {
                JOptionPane.showMessageDialog(this, "Technical Test is not available.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // View Test History button action
        historyBtn.addActionListener(e -> {
            this.dispose();
            new TestHistory(studentId, studentName);
        });

        setVisible(true);
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200, 50));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                btn.setBackground(bg.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bg);
            }
        });

        return btn;
    }

    private void checkTechnicalEligibility(JButton technicalBtn) {
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "SELECT marks FROM result " +
                         "WHERE student_id = ? " +
                         "ORDER BY result_id DESC LIMIT 1"; // last test attempted
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    int marks = rs.getInt("marks");
                    technicalBtn.setEnabled(marks > 2); // enable if marks > 25
                } else {
                    technicalBtn.setEnabled(false); // no previous test
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** Check if questions exist in the database for a given testId */
    private boolean isTestAvailable(int testId) {
        boolean available = false;
        String sql = "SELECT COUNT(*) AS total FROM questions WHERE test_id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, testId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("total");
                available = count > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return available;
    }
}
