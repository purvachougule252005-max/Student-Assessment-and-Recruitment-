package DKTE.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Rules extends JFrame {

    private String studentname;
    private int testId;
    private int studentId;

    public Rules(int studentId, String studentname, int testId) {
        this.studentId = studentId;
        this.studentname = studentname;
        this.testId = testId;

        setTitle("Test Rules");
        setSize(800, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 245)); // light gray background

        ImageIcon icon = new ImageIcon("intlogo.png");
        setIconImage(icon.getImage());

        // Heading
        JLabel heading = new JLabel("Test Rules", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(new Color(30, 60, 120));
        heading.setBounds(150, 20, 500, 50);
        heading.setBorder(BorderFactory.createMatteBorder(0, 0, 4, 0, new Color(30, 60, 120)));
        add(heading);

        // Rules TextArea
        String[] rules = {
            "1. The test duration is 30 minutes.",
            "2. Each correct answer carries 1 mark.",
            "3. No negative marking for wrong answers.",
            "4. Do not close the window during the test.",
            "5. Attempt all questions in the given time.",
            "6. Switching to other applications may terminate the test.",
            "7. Use of calculators or mobile phones is prohibited.",
            "8. Do not refresh or resize the window.",
            "9. Once submitted, answers cannot be changed.",
            "10. Ensure stable internet connection during the test."
        };

        JTextArea rulesArea = new JTextArea();
        rulesArea.setEditable(false);
        rulesArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        rulesArea.setForeground(new Color(50, 50, 50));
        rulesArea.setBackground(Color.WHITE);
        rulesArea.setMargin(new Insets(10, 15, 10, 15));
        rulesArea.setLineWrap(true);
        rulesArea.setWrapStyleWord(true);
        for (String r : rules) rulesArea.append(r + "\n\n");

        JScrollPane scrollpane = new JScrollPane(rulesArea);
        scrollpane.setBounds(50, 80, 680, 380);
        scrollpane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
        add(scrollpane);

        // Checkbox
        JCheckBox acceptCheck = new JCheckBox("I have read and accept the rules.");
        acceptCheck.setBounds(50, 500, 400, 30);
        acceptCheck.setForeground(new Color(30, 60, 120));
        acceptCheck.setBackground(new Color(245, 245, 245));
        acceptCheck.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(acceptCheck);

        // Buttons
        JButton startButton = new JButton("Attempt Quiz");
        startButton.setBounds(600, 550, 150, 45);
        startButton.setEnabled(false);
        styleButton(startButton, new Color(58, 123, 213), new Color(40, 90, 180));
        add(startButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(50, 550, 150, 45);
        styleButton(backButton, new Color(220, 53, 69), new Color(180, 40, 50));
        add(backButton);

        // Enable start button on checkbox select
        acceptCheck.addActionListener(e -> startButton.setEnabled(acceptCheck.isSelected()));

        // Button actions
        startButton.addActionListener(e -> {
            this.dispose();
            new TakeTest(studentId,studentname,testId); // pass correct parameters
        });

        backButton.addActionListener(e -> {
            this.dispose();
            new TestPage(studentId, studentname,testId);
        });
        setVisible(true);
    }

    // Method to style buttons with hover effect
    private void styleButton(JButton button, Color normalColor, Color hoverColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(normalColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(normalColor.darker(), 2));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normalColor);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

}
