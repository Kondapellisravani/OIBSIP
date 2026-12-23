package com.exam.system;
import javax.swing.*;
import java.awt.Font;
import java.awt.Color;
public class ProfileFrame extends JFrame {
	public ProfileFrame() {
setTitle("Student Profile");
setSize(500,400);
setLayout(null);
getContentPane().setBackground(new Color(230,240,255));
JLabel heading = new JLabel("STUDENT PROFILE");
heading.setBounds(130, 15, 280, 35);
heading.setFont(new Font("Arial", Font.BOLD, 24));
heading.setForeground(new Color(41, 76, 120));
add(heading);

JLabel nameLabel = new JLabel("Username:");
nameLabel.setBounds(50, 60, 120, 30);
nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
add(nameLabel);

JTextField nameField = new JTextField();
nameField.setText(UserData.username);
nameField.setBounds(180, 60, 200, 30);
nameField.setFont(new Font("Arial", Font.PLAIN, 14));
add(nameField);

JLabel passLabel = new JLabel("Password:");
passLabel.setBounds(50, 110, 120, 30);
passLabel.setFont(new Font("Arial", Font.BOLD, 14));
add(passLabel);

JPasswordField passField = new JPasswordField();
passField.setBounds(180, 110, 200, 30);
passField.setFont(new Font("Arial", Font.PLAIN, 14));
add(passField);

JButton backButton = new JButton("Back to Dashboard");
backButton.setBounds(120, 240, 220, 35);
backButton.setBackground(new Color(46, 204, 113));
backButton.setForeground(Color.WHITE);
add(backButton);

JButton updateButton=new JButton("Update Profile");
updateButton.setBounds(150,180,180,35);
add(updateButton);
updateButton.setBackground(new Color(52, 152, 219));
updateButton.setForeground(Color.WHITE);
backButton.addActionListener(e -> {
    new DashboardFrame();
    dispose();
});

updateButton.addActionListener(e -> {
    String newUsername = nameField.getText().trim();
    String newPassword = new String(passField.getPassword());

    if (newUsername.isEmpty() || newPassword.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please enter username and password!");
    } 
    else {
        UserData.username = newUsername;
        UserData.password = newPassword;
        JOptionPane.showMessageDialog(this,
        	    "Profile Updated Successfully!");

        	new DashboardFrame();
        	dispose();
    }
});
 setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
 setLocationRelativeTo(null);
 setVisible(true);
	}
 public static void main(String[] args) {
	    new ProfileFrame();
	
	}
}
