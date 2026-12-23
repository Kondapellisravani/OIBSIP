package com.exam.system;
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
public class ResultFrame extends JFrame{
	public ResultFrame(int score,int answer1,int answer2,int timeTaken) {
		setTitle("Exam Result");
		setSize(500,500);
		setLayout(null);
		getContentPane().setBackground(new Color(230,240,255));
		
		JLabel heading=new JLabel("EXAM RESULT");
		heading.setBounds(130,40,250,40);
		heading.setFont(new Font("Arial",Font.BOLD,28));
		add(heading);
		heading.setForeground(new Color(41,76,120));
		
		JLabel message=new JLabel("Congratulations!");
		message.setBounds(150,120,250,30);
		message.setFont(new Font("Arial",Font.BOLD,22));
		add(message);
		message.setForeground(new Color(39, 174, 96));
		
		JLabel marks=new JLabel("your Marks:"+score+"/2");
		marks.setBounds(150,180,250,30);
		marks.setFont(new Font("arial",Font.PLAIN,20));
		add(marks);
		marks.setForeground(new Color(52, 152, 219));
		int minutes = timeTaken / 60;
		int seconds = timeTaken % 60;

		JLabel time = new JLabel(
		    "Time Taken: " + minutes + " min " + seconds + " sec"
		);
		time.setBounds(150, 215, 300, 30);
		time.setFont(new Font("Arial", Font.PLAIN, 18));
		add(time);
		
		JLabel correct = new JLabel("Correct Answers: " + score);
		correct.setBounds(150, 250, 250, 30);
		correct.setFont(new Font("Arial", Font.PLAIN, 18));
		add(correct);
		correct.setForeground(new Color(39, 174, 96));

		JLabel wrong = new JLabel("Wrong Answers: " + (2 - score));
		wrong.setBounds(150, 290, 250, 30);
		wrong.setFont(new Font("Arial", Font.PLAIN, 18));
		add(wrong);
		wrong.setForeground(new Color(231, 76, 60));
		
		String studentAnswer1="Not Answered";
		if(answer1==1)studentAnswer1="python";
		if(answer1==2)studentAnswer1="Java";
		if(answer1==3)studentAnswer1="C++";
		if(answer1==4)studentAnswer1="HTML";
		
		String studentAnswer2="Not Answered";
		if(answer2==1)studentAnswer2="class";
		if(answer2==2)studentAnswer2="new";
		if(answer2==3)studentAnswer2="static";
		if(answer2==4)studentAnswer2="void";	
		
		JLabel review1=new JLabel(
				"Q1 Your Answer: "+studentAnswer1+"|Correct:Java");
		review1.setBounds(30,345,450,25);
		review1.setFont(new Font("Arial",Font.PLAIN,14));
		add(review1);
		
		JLabel review2=new JLabel(
				"Q2 Your Answer:"+studentAnswer2+"|Correct:new");
		review2.setBounds(30,370,450,25);
		review2.setFont(new Font("Arial",Font.PLAIN,14));
		add(review2);
		saveResult(score,answer1,answer2);
		JButton logoutButton = new JButton("Logout");
		logoutButton.setBounds(120, 400, 110, 40);
		logoutButton.setBackground(new Color(46, 204, 113));
		logoutButton.setForeground(Color.WHITE);
		add(logoutButton);

		logoutButton.addActionListener(e -> {
		    new LoginFrame();
		    dispose();
		});
				JButton closeButton=new JButton("Close");
		closeButton.setBounds(260,400,110,40);
		add(closeButton);
		closeButton.setBackground(new Color(231, 76, 60));
		closeButton.setForeground(Color.WHITE);
		
		closeButton.addActionListener(e->dispose());
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);
		
		
	}
	public void saveResult(int score, int answer1, int answer2) {

	    try {
	        FileWriter writer = new FileWriter("exam_results.txt", true);

	        writer.write("Username: " + UserData.username + "\n");
	        writer.write("Total Marks: " + score + "/2\n");
	        String q1 = "Not Answered";

	        if(answer1 == 1) q1 = "Python";
	        if(answer1 == 2) q1 = "Java";
	        if(answer1 == 3) q1 = "C++";
	        if(answer1 == 4) q1 = "HTML";

	        String q2 = "Not Answered";

	        if(answer2 == 1) q2 = "class";
	        if(answer2 == 2) q2 = "new";
	        if(answer2 == 3) q2 = "static";
	        if(answer2 == 4) q2 = "void";

	        writer.write("Q1 Answer: " + q1 + "\n");
	        writer.write("Q2 Answer: " + q2 + "\n");
	        writer.write("-------------------------\n");
	        writer.close();

	        System.out.println("Result Saved Successfully!");

	    } catch (IOException e) {
	        System.out.println("Error saving result!");
	        e.printStackTrace();
	    }
	}
}
