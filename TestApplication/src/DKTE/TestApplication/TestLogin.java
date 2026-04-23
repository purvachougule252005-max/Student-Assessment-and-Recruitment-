package DKTE.TestApplication;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class TestLogin extends JFrame {

	JButton nextButton;
	JButton backButton;
    TestLogin() {
    	setTitle("Intervue");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 500);
        this.setLocation(200, 150);
        this.setLayout(null);
        this.setResizable(false);

        ImageIcon icon = new ImageIcon("intlogo.png");
        this.setIconImage(icon.getImage());
       
        ImageIcon originalIcon = new ImageIcon("test1.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(1000, 500, Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(scaledImage);

    
        JLabel imgLabel = new JLabel(image);
        imgLabel.setBounds(0, 0, 1000, 500);

      
        nextButton = new JButton();
        nextButton.setBounds(1100, 420, 80, 30); 
        
        backButton = new JButton("Back");
        backButton.setBounds(350, 350, 80, 30);
      
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 1200, 500);

        imgLabel.setBounds(0, 0, 1000, 500);
        nextButton.setBounds(450, 350, 80, 30);
     
        
        backButton.setFocusable(false);
        backButton.setBackground(Color.LIGHT_GRAY);
        backButton.setBorder(BorderFactory.createEtchedBorder());
        
        backButton.addActionListener(e -> {
        	
        	if(e.getSource() == backButton){
				this.setVisible(false);
			}
        });
        
		nextButton.addActionListener(e -> {
				this.dispose();
				
				new Rules();
	
			
		});
		nextButton.setText("Next");
		nextButton.setFocusable(false);
		nextButton.setVerticalTextPosition(JButton.BOTTOM);
		nextButton.setHorizontalTextPosition(JButton.CENTER);
		nextButton.setBackground(Color.LIGHT_GRAY);
		nextButton.setBorder(BorderFactory.createEtchedBorder());

        layeredPane.add(imgLabel, Integer.valueOf(0));
        layeredPane.add(nextButton, Integer.valueOf(1)); 
        layeredPane.add(backButton, Integer.valueOf(1));

        this.add(layeredPane);
        this.setVisible(true);
    }



 
}
