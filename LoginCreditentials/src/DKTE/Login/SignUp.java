package DKTE.Login;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.regex.Pattern;
import javax.swing.*;

public class SignUp {

    private JFrame createFullScreenFrame(String title) {
        JFrame frame = new JFrame(title);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        return frame;
    }

    public void showSignupPage() {
        JFrame frame = createFullScreenFrame("Signup");

        JPanel container = new JPanel(new GridLayout(1, 2));

        JPanel leftPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image img = new ImageIcon("signuppage.png").getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        leftPanel.setLayout(new GridBagLayout());

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(38, 37, 37));
        rightPanel.setLayout(null);

        JLabel title = new JLabel("Register");
        title.setBounds(300, 20, 200, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        rightPanel.add(title);

        // ===== Name =====
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(220, 60, 100, 25);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        nameLabel.setForeground(Color.WHITE);
        JTextField nameField = new JTextField();
        nameField.setBounds(220, 85, 250, 30);
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameField.setBackground(new Color(94, 92, 92));
        nameField.setForeground(Color.WHITE);    
        nameField.setCaretColor(Color.WHITE);
        rightPanel.add(nameLabel);
        rightPanel.add(nameField);

        // ===== Email =====
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(220, 125, 100, 25);
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        emailLabel.setForeground(Color.WHITE);
        JTextField emailField = new JTextField();
        emailField.setBounds(220, 150, 250, 30);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField.setBackground(new Color(94, 92, 92));
        emailField.setForeground(Color.WHITE);    
        emailField.setCaretColor(Color.WHITE);
        rightPanel.add(emailLabel);
        rightPanel.add(emailField);

        // ===== Phone =====
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(220, 190, 100, 25);
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        phoneLabel.setForeground(Color.WHITE);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(220, 215, 250, 30);
        phoneField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        phoneField.setBackground(new Color(94, 92, 92));
        phoneField.setForeground(Color.WHITE);    
        phoneField.setCaretColor(Color.WHITE);
        rightPanel.add(phoneLabel);
        rightPanel.add(phoneField);

        // ===== DOB =====
        JLabel dobLabel = new JLabel("DOB:");
        dobLabel.setBounds(220, 255, 100, 25);
        dobLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        dobLabel.setForeground(Color.WHITE);

        String[] days = new String[31];
        for (int i = 1; i <= 31; i++)
        	days[i - 1] = "" + i;
        JComboBox<String> dayBox = new JComboBox<>(days);
        dayBox.setBounds(220, 280, 60, 30); 
        dayBox.setFont(new Font("Arial", Font.PLAIN, 14));
        dayBox.setBackground(new Color(94, 92, 92));
        dayBox.setForeground(Color.WHITE);

        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        JComboBox<String> monthBox = new JComboBox<>(months);
        monthBox.setBounds(290, 280, 80, 30); 
        monthBox.setFont(new Font("Arial", Font.PLAIN, 14));
        monthBox.setBackground(new Color(94, 92, 92));
        monthBox.setForeground(Color.WHITE);

        String[] years = new String[80];
        for (int i = 0; i < 80; i++) years[i] = "" + (2024 - i);
        JComboBox<String> yearBox = new JComboBox<>(years);
        yearBox.setBounds(380, 280, 90, 30); 
        yearBox.setFont(new Font("Arial", Font.PLAIN, 14));
        yearBox.setBackground(new Color(94, 92, 92));
        yearBox.setForeground(Color.WHITE);

        rightPanel.add(dobLabel);
        rightPanel.add(dayBox);
        rightPanel.add(monthBox);
        rightPanel.add(yearBox);

        // ===== Password =====
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(220, 320, 100, 25);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passLabel.setForeground(Color.WHITE);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(220, 345, 250, 30);
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passField.setBackground(new Color(94, 92, 92));
        passField.setForeground(Color.WHITE);    
        passField.setCaretColor(Color.WHITE);
        rightPanel.add(passLabel);
        rightPanel.add(passField);

        JLabel rePassLabel = new JLabel("Confirm:");
        rePassLabel.setBounds(220, 385, 100, 25);
        rePassLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        rePassLabel.setForeground(Color.WHITE);
        JPasswordField rePassField = new JPasswordField();
        rePassField.setBounds(220, 410, 250, 30);
        rePassField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        rePassField.setBackground(new Color(94, 92, 92));
        rePassField.setForeground(Color.WHITE);    
        rePassField.setCaretColor(Color.WHITE);
        rightPanel.add(rePassLabel);
        rightPanel.add(rePassField);

        // ===== Buttons =====
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(180, 460, 350, 40);
        registerBtn.setBackground(new Color(58, 123, 213));
        registerBtn.setForeground(Color.WHITE);

        JButton backBtn = new JButton("Back to Login");
        backBtn.setBounds(180, 520, 350, 40);
        backBtn.setBackground(new Color(200, 100, 100));
        backBtn.setForeground(Color.WHITE);

        rightPanel.add(registerBtn);
        rightPanel.add(backBtn);

        container.add(leftPanel);
        container.add(rightPanel);

        frame.add(container);
        frame.setVisible(true);

        // ===== Register Action =====
        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String dob = dayBox.getSelectedItem() + "-" + monthBox.getSelectedItem() + "-" + yearBox.getSelectedItem();
            String pass = new String(passField.getPassword());
            String rePass = new String(rePassField.getPassword());

            String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
            String phoneRegex = "^[6-9][0-9]{9}$";

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "⚠ Fill all fields!");
                return;
            } else if (!Pattern.matches(emailRegex, email)) {
                JOptionPane.showMessageDialog(frame, "⚠ Invalid Email!");
                return;
            } else if (!Pattern.matches(phoneRegex, phone)) {
                JOptionPane.showMessageDialog(frame, "⚠ Invalid Phone Number!");
                return;
            } else if (!pass.equals(rePass)) {
                JOptionPane.showMessageDialog(frame, "⚠ Passwords do not match!");
                return;
            }

			/*
			 * // ===== Send OTP ===== String otp = OTPUtil.sendOTP(phone); String
			 * enteredOtp = JOptionPane.showInputDialog(frame,
			 * "Enter the OTP sent to your mobile:"); if (!otp.equals(enteredOtp)) {
			 * JOptionPane.showMessageDialog(frame, "❌ Invalid OTP!"); return; }
			 */

            // ===== Save to DB =====
         
            try (Connection con = DbUtil.getConnection()) {
                String sql = "INSERT INTO student (name, email, phone, DOB, password) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    stmt.setString(1, name);
                    stmt.setString(2, email);
                    stmt.setString(3, phone);
                    stmt.setString(4, dob);
                    stmt.setString(5, pass);
                    int count = stmt.executeUpdate();

                    if (count > 0) {
                        ResultSet rs = stmt.getGeneratedKeys();
                        int studentId = -1;
                        if (rs.next()) studentId = rs.getInt(1);

                        JOptionPane.showMessageDialog(frame, "✅ Signup Successful! Please login.");

                        frame.dispose();
                        // Pass studentId and name to Profile
                        new HomePage(studentId,name); 
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            new SignIn().showLoginPage();
        });
    }
}
