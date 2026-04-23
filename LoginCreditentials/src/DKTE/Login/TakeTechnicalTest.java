package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TakeTechnicalTest extends JFrame implements ActionListener {

    private JPanel mainPanel;
    private JLabel timerLabel;
    private JTextField questionField;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton backButton, nextButton, submitButton;
    private JButton[] questionNavButtons;
    private JPanel navPanel;

    private List<Question> questions;
    private int[] userAnswers;
    private int currentQuestionIndex = 0;

    private Timer timer;
    private int timeRemainingInSeconds = 1800;

    private int studentId;
    private String studentname;
    private int testId;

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

    public TakeTechnicalTest(int studentId, String studentname, int testId) {
        this.studentId = studentId;
        this.studentname = studentname;
        this.testId = testId;

        setTitle("Technical Test");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setAlwaysOnTop(true);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        // Fetch questions based on difficulty
        questions = fetchQuestionsByDifficulty(testId);
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No questions found for technical test!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        userAnswers = new int[questions.size()];
        for (int i = 0; i < userAnswers.length; i++) userAnswers[i] = -1;

        setupNavigationPanel();
        setupHeaderAndTimer();
        setupMainPanel();
        setupBottomButtons();

        loadQuestion();
        setVisible(true);
    }

    // Fetch 10 Easy, 10 Medium, 10 Hard
    private List<Question> fetchQuestionsByDifficulty(int testId) {
        List<Question> qList = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection()) {
            String sql = "SELECT * FROM questions WHERE test_id=? AND question_type=? LIMIT 10";
            String[] types = {"Easy", "Medium", "Hard"};
            for (String type : types) {
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setInt(1, testId);
                    pstmt.setString(2, type);
                    ResultSet rs = pstmt.executeQuery();
                    while (rs.next()) {
                        String q = rs.getString("question");
                        String[] opts = {
                                rs.getString("option_a"),
                                rs.getString("option_b"),
                                rs.getString("option_c"),
                                rs.getString("option_d")
                        };
                        int correct;
                        switch (rs.getString("correct_answer").toUpperCase()) {
                            case "A": correct = 0; 
                            break;
                            case "B": correct = 1; 
                            break;
                            case "C": correct = 2; 
                            break;
                            case "D": correct = 3;
                            break;
                            default: correct = -1;
                        }
                        qList.add(new Question(q, opts, correct));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return qList;
    }

    private void setupNavigationPanel() {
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
    }

    private void setupHeaderAndTimer() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(1200, 200));
        timerLabel = new JLabel("Time Left: 30:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setForeground(Color.RED);
        JPanel timerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        timerPanel.setOpaque(false);
        timerPanel.add(timerLabel);
        headerPanel.add(timerPanel, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);
        startTimer();
    }

    private void setupMainPanel() {
        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        questionField = new JTextField();
        questionField.setEditable(false);
        questionField.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.weightx = 1.0;
        mainPanel.add(questionField, gbc);

        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setBackground(Color.WHITE);

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Segoe UI", Font.PLAIN, 16));
            optionButtons[i].setBackground(Color.WHITE);
            optionButtons[i].setActionCommand(String.valueOf(i));
            optionButtons[i].addActionListener(this);
            optionGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weightx = 1.0;
        mainPanel.add(optionsPanel, gbc);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void setupBottomButtons() {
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
    }

    private void loadQuestion() {
        Question q = questions.get(currentQuestionIndex);
        questionField.setText((currentQuestionIndex + 1) + ". " + q.questionText);
        optionGroup.clearSelection();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(q.options[i]);
            if (userAnswers[currentQuestionIndex] == i) optionButtons[i].setSelected(true);
        }

        for (int i = 0; i < questions.size(); i++) {
            questionNavButtons[i].setBackground(userAnswers[i] != -1 ? Color.GREEN : Color.LIGHT_GRAY);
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
        int correct = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (userAnswers[i] == questions.get(i).correctAnswerIndex) correct++;
        }
        int marks = correct;
        String status = (marks >= 2) ? "Pass" : "Fail";

        try (Connection conn = DbUtil.getConnection()) {
            String sql = "INSERT INTO result (student_id, test_id, marks, status) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                pstmt.setInt(2, testId);
                pstmt.setInt(3, marks);
                pstmt.setString(4, status);
                pstmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving result!", "DB Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "✅ Technical Test Submitted Successfully!", "Submission", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();
        new AvailableTest(studentId, studentname);
    }
}
