package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TakeTest extends JFrame implements ActionListener {

    private JPanel mainPanel;
    private JLabel imageLabel;
    private JLabel timerLabel;
    private JTextField questionField;
    private JRadioButton[] optionButtons;
    private JTextField[] optionFields;
    private ButtonGroup optionGroup;
    private JButton backButton;
    private JButton nextButton;
    private JButton submitButton;
    private JButton[] questionNavButtons;
    private JPanel navPanel;
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int[] userAnswers;
    private Timer timer;
    private int timeRemainingInSeconds = 1800;

    // ✅ Keep studentId and testId for use in DB operations
   
    private int testId;
    private int studentId;
    private String studentname;

    // Question class
    private static class Question {
        String questionText;
        String[] options;
        int correctAnswerIndex;

        Question(String questionText, String[] options, int correctAnswerIndex) {
            this.questionText = questionText;
            this.options = options;
            this.correctAnswerIndex = correctAnswerIndex;
        }
    }

    // ✅ Constructor now accepts both testId and studentId
    public TakeTest(int studentId,String studentname,int testId) {
        setTitle("Take a Test");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);         
        setAlwaysOnTop(true);     
        setResizable(false);         
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        this.testId = testId;
        this.studentId = studentId;
        this.studentname = studentname;

        // Fetch questions from DB
        questions = fetchQuestionsFromDatabase(testId);
		/*
		 * if (questions.isEmpty()) { JOptionPane.showMessageDialog(this,
		 * "No questions found in database for test_id = " + testId, "Error",
		 * JOptionPane.ERROR_MESSAGE); new HomePage(studentId,studentname); }
		 */

        userAnswers = new int[questions.size()];
        for (int i = 0; i < userAnswers.length; i++) userAnswers[i] = -1;

        // Navigation Panel (right side)
        navPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        navPanel.setBorder(BorderFactory.createTitledBorder("Questions"));
        navPanel.setPreferredSize(new Dimension(100, 0));

        JScrollPane scrollPane = new JScrollPane(navPanel);
        scrollPane.setPreferredSize(new Dimension(150, 0));
        add(scrollPane, BorderLayout.EAST);

        questionNavButtons = new JButton[questions.size()];
        for (int i = 0; i < questions.size(); i++) {
            questionNavButtons[i] = new JButton(String.valueOf(i + 1));
            questionNavButtons[i].setBackground(Color.LIGHT_GRAY);
            questionNavButtons[i].setOpaque(true);
            questionNavButtons[i].setBorderPainted(false);

            int index = i;
            questionNavButtons[i].addActionListener(e -> {
                currentQuestionIndex = index;
                loadQuestion();
            });

            navPanel.add(questionNavButtons[i]);
        }

        add(navPanel, BorderLayout.EAST);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon headerIcon = new ImageIcon("testpage.png");
                g.drawImage(headerIcon.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        headerPanel.setPreferredSize(new Dimension(1200, 400));

        JPanel timerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        timerPanel.setOpaque(false);
        timerLabel = new JLabel("Time Left: 30:00  ");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setForeground(Color.RED);
        timerPanel.add(timerLabel);

        headerPanel.add(timerPanel, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);
        startTimer();

        // Main content
        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        questionField = new JTextField();
        questionField.setEditable(false);
        questionField.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.weightx = 1.0;
        mainPanel.add(questionField, gbc);

        // Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBackground(Color.WHITE);

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Segoe UI", Font.PLAIN, 16));
            optionButtons[i].setBackground(Color.WHITE);
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

            optionButtons[i].setActionCommand(String.valueOf(i));
            optionButtons[i].addActionListener(this);

            optionGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }

        // Add options panel under question
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        mainPanel.add(optionsPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        submitButton = new JButton("Submit");
        btnPanel.add(backButton);
        btnPanel.add(nextButton);
        btnPanel.add(submitButton);

        backButton.addActionListener(this);
        nextButton.addActionListener(this);
        submitButton.addActionListener(this);

        add(btnPanel, BorderLayout.SOUTH);

        loadQuestion();
        setVisible(true);
    }

    // ✅ testId parameter fixed
    private List<Question> fetchQuestionsFromDatabase(int testId) {
        List<Question> qList = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "SELECT * FROM questions WHERE test_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, testId);
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    String q = rs.getString("question");
                    String[] opts = {
                            rs.getString("option_a"),
                            rs.getString("option_b"),
                            rs.getString("option_c"),
                            rs.getString("option_d")
                    };
                    String ans = rs.getString("correct_answer");
                    int correct;
                    switch (ans.toUpperCase()) {
                        case "A": correct = 0; break;
                        case "B": correct = 1; break;
                        case "C": correct = 2; break;
                        case "D": correct = 3; break;
                        default: correct = -1;
                    }
                    qList.add(new Question(q, opts, correct));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return qList;
    }

    private void loadQuestion() {
        Question q = questions.get(currentQuestionIndex);
        questionField.setText((currentQuestionIndex + 1) + ". " + q.questionText);

        optionGroup.clearSelection();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(q.options[i]);
            if (userAnswers[currentQuestionIndex] == i) {
                optionButtons[i].setSelected(true);
            }
        }

        // Update navigation button colors
        for (int i = 0; i < questions.size(); i++) {
            if (userAnswers[i] != -1) {
                questionNavButtons[i].setBackground(Color.GREEN);
            } else {
                questionNavButtons[i].setBackground(Color.LIGHT_GRAY);
            }
        }

        backButton.setEnabled(currentQuestionIndex > 0);
        nextButton.setEnabled(currentQuestionIndex < questions.size() - 1);
        submitButton.setVisible(currentQuestionIndex == questions.size() - 1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JRadioButton) {
            userAnswers[currentQuestionIndex] = Integer.parseInt(e.getActionCommand());
        } else if (e.getSource() == backButton) {
            currentQuestionIndex--;
            loadQuestion();
        } else if (e.getSource() == nextButton) {
            currentQuestionIndex++;
            loadQuestion();
        } else if (e.getSource() == submitButton) {
            submitTest();
        }
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            if (timeRemainingInSeconds > 0) {
                timeRemainingInSeconds--;
                int m = timeRemainingInSeconds / 60;
                int s = timeRemainingInSeconds % 60;
                timerLabel.setText(String.format("Time Left: %02d:%02d", m, s));
            } else {
                timer.stop();
                submitTest();
            }
        });
        timer.start();
    }

    private void submitTest() {
        timer.stop();

        // Calculate marks internally, user won't see it
        int correct = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (userAnswers[i] == questions.get(i).correctAnswerIndex) correct++;
        }

        int marks = correct; // 1 mark per question
        String status = (marks >= 2) ? "Pass" : "Fail";

        // Store result in DB
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "INSERT INTO result (student_id, test_id, marks, status) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId); // Logged-in student
                pstmt.setInt(2, testId);    // Current test
                pstmt.setInt(3, marks);     // Calculated marks
                pstmt.setString(4, status); // Pass/Fail
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error saving result to database!",
                    "DB Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        
        JOptionPane.showMessageDialog(this,
                "✅ Test Submitted Successfully!",
                "Submission", JOptionPane.INFORMATION_MESSAGE);

        // Close test window
        this.dispose();

        // Optionally return to profile or login page
        new AvailableTest(studentId, studentname);
 // Pass studentId and name if needed
    }


    // ✅ Getter methods implemented here
    private int getLoggedInStudentId() {
        return studentId;
    }

    private int getCurrentTestId() {
        return testId;
    }
}

