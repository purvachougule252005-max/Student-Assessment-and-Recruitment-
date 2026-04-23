package DKTE.Login;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;

public class SignIn {

    private JFrame createFullScreenFrame(String title) {
        JFrame frame = new JFrame(title);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon icon = new ImageIcon("intlogo.png");
        frame.setIconImage(icon.getImage());
        frame.setLocationRelativeTo(null);
        return frame;
    }

   
    public void showLoginPage() {
        JFrame frame = createFullScreenFrame("Login");

        JPanel container = new JPanel(new GridLayout(1, 2));

       
        JPanel leftPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image img = new ImageIcon("loginPage.png").getImage();
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        leftPanel.setLayout(new GridBagLayout());
        

        
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(38, 37, 37));
        rightPanel.setLayout(null);

        JLabel title = new JLabel("Login");
        title.setBounds(250, 40, 200, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        rightPanel.add(title);

        
        JLabel nameLabel = new JLabel("Username/Email:");
        nameLabel.setBounds(180, 100, 150, 25);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        nameLabel.setForeground(Color.WHITE);
        JTextField userField = new JTextField();
        userField.setBounds(180, 125, 250, 30);
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userField.setBackground(new Color(94, 92, 92));
        userField.setForeground(Color.WHITE);    
        userField.setCaretColor(Color.WHITE);
         
        

        rightPanel.add(nameLabel);
        rightPanel.add(userField);

       
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(180, 170, 150, 25);
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        JPasswordField passField = new JPasswordField();
        passField.setBounds(180, 195, 250, 30);
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passField.setBackground(new Color(94, 92, 92));
        passField.setForeground(Color.WHITE);    
        passField.setCaretColor(Color.WHITE);
         

        rightPanel.add(passLabel);
        rightPanel.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(160, 260, 300, 40);
        loginBtn.setBackground(new Color(58, 123, 213));
        loginBtn.setForeground(Color.WHITE);

        JButton signupBtn = new JButton("Create Account");
        signupBtn.setBounds(160, 320, 300, 40);
        signupBtn.setBackground(new Color(58, 213, 174));
        signupBtn.setForeground(Color.WHITE);

        JButton adminBtn = new JButton("Admin Login");
        adminBtn.setBounds(160, 380, 300, 40);
        adminBtn.setBackground(new Color(255, 94, 98));
        adminBtn.setForeground(Color.WHITE);

        rightPanel.add(userField);
        rightPanel.add(passField);
        rightPanel.add(loginBtn);
        rightPanel.add(signupBtn);
        rightPanel.add(adminBtn);

        container.add(leftPanel);
        container.add(rightPanel);

        frame.add(container);
        frame.setVisible(true);

       
        loginBtn.addActionListener(e -> {
            String userInput = userField.getText().trim();
            String pass = new String(passField.getPassword());

            try (Connection con = DbUtil.getConnection()) {
                String sql = "SELECT * FROM student WHERE (name=? OR email=?) AND password=?";
               try(PreparedStatement ps = con.prepareStatement(sql)){
            	   ps.setString(1, userInput);
                   ps.setString(2, userInput);
                   ps.setString(3, pass);

                   ResultSet rs = ps.executeQuery();
                   if (rs.next()) {
                       int studentId = rs.getInt("student_id"); // Get logged-in student ID
                       String name = rs.getString("name");

                       frame.dispose();
                       JOptionPane.showMessageDialog(null, "✅ Login Successful! Welcome " + name);

                       userField.setText("");
                       passField.setText("");

                   
                      new HomePage(studentId,name);
                       

                   } else {
                       JOptionPane.showMessageDialog(frame, "❌ Invalid Username/Email or Password");
                       passField.setText("");
                   } 
               }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "DB Error: " + ex.getMessage());
            }
        });

        
        signupBtn.addActionListener(e -> { 
        	frame.dispose(); 
        	new SignUp().showSignupPage(); 
        });
        
        adminBtn.addActionListener(e -> { 
        	frame.dispose();
        	new AdminLogin().showAdminLoginPage();
        });

    }

    public static void main(String[] args) {
    	new SignIn().showLoginPage(); 
    }
    
}
