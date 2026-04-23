package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TestHistory extends JFrame {

    private int studentId;
    private String studentName;

    // ======== Test Result Model ========
    private static class TestResult {
        int testId;
        String testName;
        int marks;
        String status;

        TestResult(int testId, String testName, int marks, String status) {
            this.testId = testId;
            this.testName = testName;
            this.marks = marks;
            this.status = status;
        }
    }

    // ======== Interview Result Model ========
    private static class InterviewResult {
        int interviewId;
        Timestamp interviewDate;
        String result;

        InterviewResult(int interviewId, Timestamp interviewDate, String result) {
            this.interviewId = interviewId;
            this.interviewDate = interviewDate;
            this.result = result;
        }
    }

    public TestHistory(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;

        setTitle("Attempted Tests and Interview Details: " + studentName);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Attempted Tests", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(45, 45, 45));
        heading.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        add(heading, BorderLayout.NORTH);

        // Panel to hold both test and interview sections
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);

        // ==================== TEST RESULTS SECTION ====================
        JPanel testPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 25));
        testPanel.setBackground(Color.WHITE);
        List<TestResult> testResults = fetchTestResults();

        if (testResults.isEmpty()) {
            JLabel noTests = new JLabel("No tests attempted yet.", SwingConstants.CENTER);
            noTests.setFont(new Font("Segoe UI", Font.BOLD, 18));
            noTests.setForeground(new Color(100, 100, 100));
            mainPanel.add(noTests);
        } else {
            for (TestResult tr : testResults) {
                JPanel card = createTestCard(tr, testPanel);
                testPanel.add(card);
            }
            mainPanel.add(testPanel);
        }

        // ==================== INTERVIEW SECTION ====================
        JLabel interviewHeading = new JLabel("Interview Details", SwingConstants.CENTER);
        interviewHeading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        interviewHeading.setForeground(new Color(45, 45, 45));
        interviewHeading.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        mainPanel.add(interviewHeading);

        JPanel interviewPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 25));
        interviewPanel.setBackground(Color.WHITE);
        List<InterviewResult> interviews = fetchInterviewResults();

        if (interviews.isEmpty()) {
            JLabel noInterviews = new JLabel("No interview scheduled or completed yet.", SwingConstants.CENTER);
            noInterviews.setFont(new Font("Segoe UI", Font.BOLD, 18));
            noInterviews.setForeground(new Color(100, 100, 100));
            mainPanel.add(noInterviews);
        } else {
            for (InterviewResult ir : interviews) {
                JPanel card = createInterviewCard(ir);
                interviewPanel.add(card);
            }
            mainPanel.add(interviewPanel);
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // ==================== BACK BUTTON ====================
        JButton backBtn = new JButton("Back") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(58, 123, 213),
                                                     0, getHeight(), new Color(0, 210, 255));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
            }
        };
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setPreferredSize(new Dimension(140, 45));
        backBtn.addActionListener(e -> {
            this.dispose();
            new HomePage(studentId, studentName);
        });
        backBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        });

        JPanel backPanel = new JPanel();
        backPanel.setBackground(Color.WHITE);
        backPanel.add(backBtn);
        add(backPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ==================== FETCH TEST RESULTS ====================
    private List<TestResult> fetchTestResults() {
        List<TestResult> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "SELECT r.test_id, t.test_name, r.marks, r.status " +
                         "FROM result r JOIN test t ON r.test_id = t.test_id " +
                         "WHERE r.student_id = ? ORDER BY r.result_id ASC";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    list.add(new TestResult(
                            rs.getInt("test_id"),
                            rs.getString("test_name"),
                            rs.getInt("marks"),
                            rs.getString("status")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==================== FETCH INTERVIEW RESULTS ====================
    private List<InterviewResult> fetchInterviewResults() {
        List<InterviewResult> list = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "SELECT interview_id, interview_date, result FROM interview WHERE student_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    list.add(new InterviewResult(
                            rs.getInt("interview_id"),
                            rs.getTimestamp("interview_date"),
                            rs.getString("result")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==================== CREATE TEST CARD ====================
    private JPanel createTestCard(TestResult tr, JPanel parentPanel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(220, 140));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel testName = new JLabel(tr.testName, SwingConstants.CENTER);
        testName.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel marksLabel = new JLabel("Marks: " + tr.marks, SwingConstants.CENTER);
        marksLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        card.add(testName, BorderLayout.NORTH);
        card.add(marksLabel, BorderLayout.CENTER);

        // Hover and click actions
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(220, 235, 255));
            }
            public void mouseExited(MouseEvent e) {
                card.setBackground(Color.WHITE);
            }
            public void mouseClicked(MouseEvent evt) {
                String msg = "Test: " + tr.testName +
                             "\nMarks: " + tr.marks +
                             "\nStatus: " + tr.status;
                if (tr.marks > 2) {
                    msg += "\n✅ Eligible for Next Test!";
                } else {
                    msg += "\n❌ Not eligible for Next Test.";
                }
                JOptionPane.showMessageDialog(card, msg, "Test Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        return card;
    }

    // ==================== CREATE INTERVIEW CARD ====================
    private JPanel createInterviewCard(InterviewResult ir) {
        JPanel card = new JPanel(new GridLayout(3, 1));
        card.setPreferredSize(new Dimension(250, 120));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel idLabel = new JLabel("Interview ID: " + ir.interviewId, SwingConstants.CENTER);
        JLabel dateLabel = new JLabel("Date: " + ir.interviewDate, SwingConstants.CENTER);
        JLabel resultLabel = new JLabel("Result: " + (ir.result == null ? "Pending" : ir.result), SwingConstants.CENTER);

        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resultLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        card.add(idLabel);
        card.add(dateLabel);
        card.add(resultLabel);

        return card;
    }
}
