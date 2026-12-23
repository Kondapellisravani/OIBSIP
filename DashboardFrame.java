package com.exam.system;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame{
public DashboardFrame() {
	setTitle("Student Dashboard");
	setSize(700,550);
	setLayout(null);
	getContentPane().setBackground(new Color(230,240,255));
	
	JLabel heading=new JLabel("STUDENT DASHBOARD");
	heading.setBounds(180,40,400,40);
	heading.setForeground(new Color(41, 76, 120));
	heading.setFont(new Font( "Arial",Font.BOLD,26));
	add(heading);

    JLabel welcome = new JLabel(
        "Welcome, " + UserData.username
    );
    welcome.setBounds(230, 110, 300, 35);
    welcome.setFont(new Font("Arial", Font.BOLD, 20));
    add(welcome);

    JButton examButton = new JButton("Start Exam");
    examButton.setBounds(240, 190, 200, 45);
    add(examButton);
    examButton.setBackground(new Color(52,152,219));
    examButton.setForeground(Color.WHITE);

    JButton profileButton = new JButton("My Profile");
    profileButton.setBounds(240, 260, 200, 45);
    add(profileButton);
    profileButton.setBackground(new Color(46,204,113));
    profileButton.setForeground(Color.WHITE);

    JButton historyButton = new JButton("Previous Results");
    historyButton.setBounds(240, 330, 200, 45);
    add(historyButton);
    historyButton.setBackground(new Color(155,89,182));
    historyButton.setForeground(Color.WHITE);
    
    JButton logoutButton = new JButton("Logout");
    logoutButton.setBounds(240, 400, 200, 45);
    add(logoutButton);
    logoutButton.setBackground(new Color(231,76,60));
    logoutButton.setForeground(Color.WHITE);
    
    examButton.addActionListener(e -> {
        new ExamFrame();
        dispose();
    });

    profileButton.addActionListener(e -> {
        new ProfileFrame();
    });

    historyButton.addActionListener(e -> {
        new HistoryFrame();
    });
    JButton exitButton = new JButton("Exit");
    exitButton.setBounds(240, 460, 200, 45);
    add(exitButton);

    exitButton.setBackground(new Color(52, 73, 94));
    exitButton.setForeground(Color.WHITE);
    
    logoutButton.addActionListener(e -> {
        new LoginFrame();
        dispose();
    });
    exitButton.addActionListener(e -> {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    });
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setVisible(true);
}

}

