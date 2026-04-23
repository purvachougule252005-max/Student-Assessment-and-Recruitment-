package DKTE.Login;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;

public class AdminLogin {


	   

	    private JFrame createScreenFrame(String title) {
	        JFrame frame = new JFrame(title);
	        frame.setSize(500,500);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setResizable(false);
	        frame.setLocationRelativeTo(null);
	        ImageIcon icon = new ImageIcon("intlogo.png");
	        frame.setIconImage(icon.getImage());
	        return frame;
	    }

	    public void showAdminLoginPage() {
	        JFrame frame = createScreenFrame("Admin Login");

	        JPanel panel = new JPanel();
	        panel.setLayout(null);
	        panel.setBackground(new Color(160, 225, 232));
	        
	        JLabel title = new JLabel("Admin Login");
	        title.setBounds(200, 50, 400, 40);
	        title.setFont(new Font("Arial", Font.BOLD, 28));
	        panel.add(title);

	    
	        JLabel userLabel = new JLabel("Username:");
	        userLabel.setBounds(100, 120, 130, 35);
	        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));

	        JTextField userField = new JTextField();
	        userField.setBounds(240, 120, 200, 35);

	        
	        JLabel passLabel = new JLabel("Password:");
	        passLabel.setBounds(100, 180, 130, 35);
	        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));

	        JPasswordField passField = new JPasswordField();
	        passField.setBounds(240, 180, 200, 35);

	        
	        JButton loginBtn = new JButton("Login as Admin");
	        loginBtn.setBounds(100, 240, 340, 40);
	        loginBtn.setBackground(new Color(255, 94, 98));
	        loginBtn.setForeground(Color.WHITE);

	        JButton backBtn = new JButton("Back");
	        backBtn.setBounds(100, 300, 340, 40);
	        backBtn.setBackground(new Color(150, 150, 150));
	        backBtn.setForeground(Color.WHITE);

	       
	        panel.setLayout(null);
	        panel.add(userLabel);
	        panel.add(userField);
	        panel.add(passLabel);
	        panel.add(passField);
	        panel.add(loginBtn);
	        panel.add(backBtn);

	       
	        frame.add(panel);
	        frame.setSize(600, 450);
	        frame.setLocationRelativeTo(null);
	        frame.setVisible(true);


	        loginBtn.addActionListener(e -> {
	            String user = userField.getText();
	            String pass = new String(passField.getPassword());
	            
	           

	            try (Connection con = DbUtil.getConnection()) {
	                String sql = "SELECT * FROM admin WHERE admin_name=? AND admin_password=?";
	                PreparedStatement ps = con.prepareStatement(sql);
	                ps.setString(1, user);
	                ps.setString(2, pass);

	                ResultSet rs = ps.executeQuery();
	                if (rs.next()) {
	                	if(user.isEmpty()) {
	                		JOptionPane.showMessageDialog(frame, "ENTER THE LOGIN CREDENTIALS");
	                	}
	                    frame.dispose();
	                    new AdminHome().showAdminHome(user);
	                    JOptionPane.showMessageDialog(frame, "✅ Admin Login Successful!");
	                } else {
	                    JOptionPane.showMessageDialog(frame, "❌ Invalid Admin Credentials!");
	                }
	            } catch (Exception ex) {
	                ex.printStackTrace();
	                JOptionPane.showMessageDialog(frame, "DB Error: " + ex.getMessage());
	            }
	        });


	        backBtn.addActionListener(e -> {
	            frame.dispose();
	            new SignIn().showLoginPage();
	        });
	    }
}

	
