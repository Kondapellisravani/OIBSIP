package com.exam.system;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
public class LoginFrame extends JFrame{
	public  LoginFrame() {
		setTitle("Online Examination System");
		setSize(400,300);
		setLayout(null);
		getContentPane().setBackground(new Color(230, 240, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLabel title=new JLabel("Student Login");
		title.setBounds(130,20,200,30);
		add(title);
		title.setFont(new Font("Arial", Font.BOLD, 24));
		title.setForeground(new Color(41,76,120));
		
		JLabel userLabel=new JLabel("Username");
		userLabel.setBounds(50,70,100,30);
		add(userLabel);
		userLabel.setFont(new Font("Arial",Font.BOLD,14));
		
		JTextField username=new JTextField();
		username.setBounds(150,70,180,30);
		add(username);
		username.setFont(new Font("Arial",Font.PLAIN,14));
		
		JLabel passLabel=new JLabel("password");
		passLabel.setBounds(50,120,100,30);
		add(passLabel);
		passLabel.setFont(new Font("Arial", Font.BOLD, 14));
		
		JPasswordField password=new JPasswordField();
		password.setBounds(150,120,180,30);
		add(password);
		password.setFont(new Font("Arial",Font.PLAIN,14));
		
		JButton loginButton=new JButton("Login");
		loginButton.setBounds(140,180,100,30);
		add(loginButton);
		loginButton.setBackground(new Color(52,152,219));
		loginButton.setForeground(Color.WHITE);
		
		loginButton.addActionListener(e->{
			String user=username.getText().trim();
			String pass=new String(password.getPassword());
			if(user.isEmpty() || pass.isEmpty()) {
			    JOptionPane.showMessageDialog(this,
			        "Please enter Username and Password!");
			}
			else if(user.equals(UserData.username) &&
			        pass.equals(UserData.password)) {

			    JOptionPane.showMessageDialog(this,"Login Successful!");
			    new DashboardFrame();
			    dispose();

			} else {
			    JOptionPane.showMessageDialog(this,
			        "Invalid Username or Password!");
			}
		});
		setLocationRelativeTo(null);
		setVisible(true);
	}
	public static void main(String[] args) {
		new LoginFrame();
			}
				
	}
		
