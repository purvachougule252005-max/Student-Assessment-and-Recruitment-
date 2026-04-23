package DKTE.Login;

import javax.swing.*;
import java.awt.*;

public class TestPage extends JFrame {

    private String studentname;
    private int testId;
    private int studentId;

    public TestPage(int studentId, String studentname, int testId) {
        this.studentId = studentId;
        this.studentname = studentname;
        this.testId = testId;

        setTitle("Intervue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        ImageIcon icon = new ImageIcon("intlogo.png");
        setIconImage(icon.getImage());

        // Background image
        ImageIcon originalIcon = new ImageIcon("test1.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(1000, 500, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaledImage));
        imgLabel.setBounds(0, 0, 1000, 500);

        // Buttons
        JButton nextButton = createStyledButton("Next", new Color(58, 123, 213));
        nextButton.setBounds(550, 350, 100, 40);

        JButton backButton = createStyledButton("Back", new Color(220, 53, 69));
        backButton.setBounds(350, 350, 100, 40);

        // Button actions
        backButton.addActionListener(e -> {
            this.dispose();
            new AvailableTest(studentId, studentname);
        });

        nextButton.addActionListener(e -> {
            this.dispose();
            new Rules(studentId, studentname, testId);
        });

        // Layered pane to put buttons on top of image
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 1000, 500);
        layeredPane.add(imgLabel, Integer.valueOf(0));
        layeredPane.add(nextButton, Integer.valueOf(1));
        layeredPane.add(backButton, Integer.valueOf(1));

        add(layeredPane);
        setVisible(true);
    }

    // Method to create stylish buttons
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        // Rounded corners
        btn.setBorder(BorderFactory.createLineBorder(bgColor.darker(), 2));
        btn.setContentAreaFilled(true);

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

 
}
