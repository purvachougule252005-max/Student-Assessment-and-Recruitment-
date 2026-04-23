package DKTE.Login;

import javax.swing.*;
import java.awt.*;

public class QuestionPanel extends JPanel {

    private JTextField questionField;
    private JTextField optionA;
    private JTextField optionB;
    private JTextField optionC;
    private JTextField optionD;
    private JComboBox<String> correctAnswerBox;
    private JRadioButton aptitudeBtn, highBtn, mediumBtn, lowBtn;
    private ButtonGroup typeGroup;

    public QuestionPanel(int qNum) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createTitledBorder("Question " + qNum));
        setBackground(Color.WHITE);

        // 🔹 Main Center Panel for Question + Options
        JPanel contentPanel = new JPanel(new GridLayout(6, 2, 10, 8));
        contentPanel.setBackground(Color.WHITE);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font textFont = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel qLabel = new JLabel("Enter Question:");
        qLabel.setFont(labelFont);
        questionField = new JTextField();
        questionField.setFont(textFont);
        questionField.setPreferredSize(new Dimension(250, 28)); // Reduced height

        JLabel aLabel = new JLabel("Option A:");
        aLabel.setFont(labelFont);
        optionA = new JTextField();
        optionA.setFont(textFont);
        optionA.setPreferredSize(new Dimension(250, 28));

        JLabel bLabel = new JLabel("Option B:");
        bLabel.setFont(labelFont);
        optionB = new JTextField();
        optionB.setFont(textFont);
        optionB.setPreferredSize(new Dimension(250, 28));

        JLabel cLabel = new JLabel("Option C:");
        cLabel.setFont(labelFont);
        optionC = new JTextField();
        optionC.setFont(textFont);
        optionC.setPreferredSize(new Dimension(250, 28));

        JLabel dLabel = new JLabel("Option D:");
        dLabel.setFont(labelFont);
        optionD = new JTextField();
        optionD.setFont(textFont);
        optionD.setPreferredSize(new Dimension(250, 28));

        JLabel correctLabel = new JLabel("Correct Answer:");
        correctLabel.setFont(labelFont);
        correctAnswerBox = new JComboBox<>(new String[]{"A", "B", "C", "D"});
        correctAnswerBox.setFont(textFont);

        // Add components to grid
        contentPanel.add(qLabel); contentPanel.add(questionField);
        contentPanel.add(aLabel); contentPanel.add(optionA);
        contentPanel.add(bLabel); contentPanel.add(optionB);
        contentPanel.add(cLabel); contentPanel.add(optionC);
        contentPanel.add(dLabel); contentPanel.add(optionD);
        contentPanel.add(correctLabel); contentPanel.add(correctAnswerBox);

        add(contentPanel, BorderLayout.CENTER);

        // 🔹 Question Type Panel at Bottom Center
        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        typePanel.setBackground(new Color(248, 249, 255));
        typePanel.setBorder(BorderFactory.createTitledBorder("Question Type"));

        aptitudeBtn = new JRadioButton("Aptitude");
        highBtn = new JRadioButton("High");
        mediumBtn = new JRadioButton("Medium");
        lowBtn = new JRadioButton("Low");

        aptitudeBtn.setBackground(typePanel.getBackground());
        highBtn.setBackground(typePanel.getBackground());
        mediumBtn.setBackground(typePanel.getBackground());
        lowBtn.setBackground(typePanel.getBackground());

        Font typeFont = new Font("Segoe UI", Font.PLAIN, 13);
        aptitudeBtn.setFont(typeFont);
        highBtn.setFont(typeFont);
        mediumBtn.setFont(typeFont);
        lowBtn.setFont(typeFont);

        typeGroup = new ButtonGroup();
        typeGroup.add(aptitudeBtn);
        typeGroup.add(highBtn);
        typeGroup.add(mediumBtn);
        typeGroup.add(lowBtn);

        typePanel.add(aptitudeBtn);
        typePanel.add(highBtn);
        typePanel.add(mediumBtn);
        typePanel.add(lowBtn);

        add(typePanel, BorderLayout.SOUTH);
    }

    // ✅ Getters
    public String getQuestion() { return questionField.getText().trim(); }
    public String getOptionA() { return optionA.getText().trim(); }
    public String getOptionB() { return optionB.getText().trim(); }
    public String getOptionC() { return optionC.getText().trim(); }
    public String getOptionD() { return optionD.getText().trim(); }
    public String getCorrectAnswer() { return (String) correctAnswerBox.getSelectedItem(); }

    // ✅ Get selected question type
    public String getQuestionType() {
        if (aptitudeBtn.isSelected()) return "Aptitude";
        if (highBtn.isSelected()) return "High";
        if (mediumBtn.isSelected()) return "Medium";
        if (lowBtn.isSelected()) return "Low";
        return "Not Selected";
    }
}
