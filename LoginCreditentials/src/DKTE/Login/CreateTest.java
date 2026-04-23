package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class CreateTest {
    private ArrayList<QuestionPanel> questionPanels = new ArrayList<>();

    public void showCreateTest(String adminUser) {
        JFrame frame = new JFrame("🧠 Create Test - Admin: " + adminUser);
        frame.setSize(1000, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(new Color(245, 247, 250));

        ImageIcon icon = new ImageIcon("intlogo.png");
        frame.setIconImage(icon.getImage());

    
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(58, 123, 213));
        JLabel headerLabel = new JLabel("Create New Test", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        frame.add(headerPanel, BorderLayout.NORTH);

    
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(250, 250, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JPanel testNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        testNamePanel.setBackground(new Color(250, 250, 255));

        JLabel testNameLabel = new JLabel("Test Name:");
        testNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        testNameLabel.setForeground(new Color(33, 37, 41));

        JTextField testNameField = new JTextField();
        testNameField.setPreferredSize(new Dimension(400, 35));
        testNameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        testNameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        testNamePanel.add(testNameLabel);
        testNamePanel.add(testNameField);
        mainPanel.add(testNamePanel);

    
        for (int i = 1; i <= 5; i++) {
            QuestionPanel qp = new QuestionPanel(i);
            questionPanels.add(qp);
            qp.setBackground(new Color(255, 255, 255));
            qp.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 230), 1),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            mainPanel.add(Box.createVerticalStrut(10));
            mainPanel.add(qp);
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        frame.add(scrollPane, BorderLayout.CENTER);

        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 15));
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton backBtn = new JButton("⬅ Back");
        backBtn.setBackground(new Color(220, 53, 69));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(150, 40));
        backBtn.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton submitBtn = new JButton("💾 Save Test");
        submitBtn.setBackground(new Color(40, 167, 69));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submitBtn.setFocusPainted(false);
        submitBtn.setPreferredSize(new Dimension(150, 40));
        submitBtn.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

      
        backBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backBtn.setBackground(new Color(200, 35, 51));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                backBtn.setBackground(new Color(220, 53, 69));
            }
        });

        submitBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                submitBtn.setBackground(new Color(33, 136, 56));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                submitBtn.setBackground(new Color(40, 167, 69));
            }
        });

        buttonPanel.add(backBtn);
        buttonPanel.add(submitBtn);
        frame.add(buttonPanel, BorderLayout.SOUTH);

  
        submitBtn.addActionListener(e -> {
            String testName = testNameField.getText().trim();
            if (testName.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "⚠ Please enter a test name!", "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }
            saveTest(frame, adminUser, testName);
        });

  
        backBtn.addActionListener(e -> {
            frame.dispose();
            new AdminHome().showAdminHome(adminUser);
        });

        frame.setVisible(true);
    }

    
    private void saveTest(JFrame frame, String adminUser, String testName) {
        try (Connection con = DbUtil.getConnection()) {
            String sqlTest = "INSERT INTO test (test_name, admin_id) VALUES (?, ?)";
            PreparedStatement psTest = con.prepareStatement(sqlTest, Statement.RETURN_GENERATED_KEYS);

            int adminId = getAdminId(con, adminUser);

            psTest.setString(1, testName);
            psTest.setInt(2, adminId);
            psTest.executeUpdate();

            ResultSet rs = psTest.getGeneratedKeys();
            int testId = 0;
            if (rs.next()) {
                testId = rs.getInt(1);
            } else {
                JOptionPane.showMessageDialog(frame, "❌ Failed to get Test ID!");
                return;
            }

            String sqlQues = "INSERT INTO questions (test_id, question, option_a, option_b, option_c, option_d, correct_answer, questiontype) VALUES (?,?,?,?,?,?,?,?)";
            try (PreparedStatement psQ = con.prepareStatement(sqlQues)) {
                for (QuestionPanel qp : questionPanels) {
                    psQ.setInt(1, testId);
                    psQ.setString(2, qp.getQuestion());
                    psQ.setString(3, qp.getOptionA());
                    psQ.setString(4, qp.getOptionB());
                    psQ.setString(5, qp.getOptionC());
                    psQ.setString(6, qp.getOptionD());
                    psQ.setString(7, qp.getCorrectAnswer());
                    psQ.setString(8, qp.getQuestionType());
                    psQ.addBatch();
                }

                psQ.executeBatch();
                JOptionPane.showMessageDialog(frame, "✅ Test Saved Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                frame.dispose();
                new AdminHome().showAdminHome(adminUser);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "❌ Error saving test: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   
    private int getAdminId(Connection con, String adminUser) throws SQLException {
        String sql = "SELECT admin_id FROM admin WHERE admin_name=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, adminUser);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("admin_id");
            } else {
                throw new SQLException("Admin user not found!");
            }
        }
    }
}
