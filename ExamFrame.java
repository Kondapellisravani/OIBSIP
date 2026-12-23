package com.exam.system;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
public class ExamFrame extends JFrame{
	int score=0;
	int questionNumber = 1;
	int timeLeft=120;
	int totalTime = 120;
	Timer examTimer;
	int answer1=0;
	int answer2=0;
	boolean examFinished = false;
	JLabel title,question,timerLabel;
	JRadioButton option1,option2,option3,option4;
	ButtonGroup options;
	JButton nextButton,previousButton,profileButton,logoutButton,historyButton,submitButton;
	public ExamFrame() {
		setTitle("Online ExaminationSystem");
		setSize(800,600);
		setLayout(null);
		getContentPane().setBackground(new Color(230,240,255));
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		addWindowListener(new WindowAdapter() {
		    public void windowClosing(WindowEvent e) {
		        int choice = JOptionPane.showConfirmDialog(
		            ExamFrame.this,
		            "Are you sure you want to quit?",
		            "Confirm Exit",
		            JOptionPane.YES_NO_OPTION
		        );

		        if (choice == JOptionPane.YES_OPTION) {
		            examTimer.stop();
		            dispose();
		        }
		    }
		});
		title=new JLabel("Online Examination");
		title.setBounds(250,30,350,40);
		title.setFont(new Font("Arial", Font.BOLD, 26));
		add(title);
		title.setForeground(new Color(41,76,120));
		
	    timerLabel=new JLabel("Time Left:02:00");
		timerLabel.setBounds(500,30,180,40);
		timerLabel.setFont(new Font("Arial",Font.BOLD,20));
		add(timerLabel);
		timerLabel.setForeground(Color.RED);
		
		
		question=new JLabel("Q1.Which language is used for Android development");
		question.setBounds(50,110,700,40);
		question.setFont(new Font("Arial", Font.BOLD, 20));
		add(question);
		question.setForeground(new Color(41,76,120));
		
		option1=new JRadioButton("Python");
		option1.setBounds(70,180,250,35);
		option1.setFont(new Font("Arial", Font.PLAIN, 18));
		add(option1);
		option1.setBackground(new Color(230, 240, 255));
		option1.setFocusPainted(false);
		
		option2=new JRadioButton("Java");
		option2.setBounds(70,230,250,35);
		option2.setFont(new Font("Arial", Font.PLAIN, 18));
		add(option2);	
		option2.setBackground(new Color(230, 240, 255));
		option2.setFocusPainted(false);
		
		option3=new JRadioButton("c++");
		option3.setBounds(70,280,250,35);
		option3.setFont(new Font("Arial", Font.PLAIN, 18));
		add(option3);
		option3.setBackground(new Color(230, 240, 255));
		option3.setFocusPainted(false);
		
		option4=new JRadioButton("HTML");
		option4.setBounds(70,330,250,35);
		option4.setFont(new Font("Arial", Font.PLAIN, 18));
		add(option4);	
		option4.setBackground(new Color(230, 240, 255));
		option4.setFocusPainted(false);
	
        options = new ButtonGroup();
        options.add(option1);
        options.add(option2);
        options.add(option3);
        options.add(option4);
        
        previousButton = new JButton("Previous");
        previousButton.setBounds(200, 450, 120, 40);
        previousButton.setFont(new Font("Arial", Font.BOLD, 16));
        previousButton.setEnabled(false);
        add(previousButton);
        previousButton.setBackground(Color.GRAY);
        previousButton.setForeground(Color.WHITE);

        nextButton = new JButton("Next");
        nextButton.setBounds(350, 450, 120, 40);
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(nextButton);
        nextButton.setBackground(new Color(52, 152, 219));
        nextButton.setForeground(Color.WHITE);
        
        profileButton = new JButton("Profile");
        profileButton.setBounds(520, 450, 120, 40);
        profileButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(profileButton);
        profileButton.setBackground(new Color(46, 204, 113));
        profileButton.setForeground(Color.WHITE);

        profileButton.addActionListener(e -> {
            new ProfileFrame();
        });
        logoutButton = new JButton("Logout");
        logoutButton.setBounds(650, 450, 120, 40);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        add(logoutButton);
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> {
            examTimer.stop();
            new LoginFrame();
            dispose();
        });
        historyButton=new JButton("previous Results");
        historyButton.setBounds(520,500,180,40);
        historyButton.setFont(new Font("Arial",Font.BOLD,16));
        add(historyButton);
        historyButton.setBackground(new Color(155, 89, 182));
        historyButton.setForeground(Color.WHITE);
        submitButton = new JButton("Submit Exam");
        submitButton.setBounds(350, 500, 150, 40);
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(new Color(231, 76, 60));
        submitButton.setForeground(Color.WHITE);
        add(submitButton);
        historyButton.addActionListener(e -> {
            examTimer.stop();
            new HistoryFrame();
            dispose();
        });
                previousButton.addActionListener(e -> {
            if (questionNumber == 2) {
            	answer2=getSelectedAnswer();

                questionNumber = 1;

                question.setText("Q1. Which language is used for Android development?");

                option1.setText("Python");
                option2.setText("Java");
                option3.setText("C++");
                option4.setText("HTML");

                selectSavedAnswer(answer1);
                previousButton.setEnabled(false);
            }
        });

        examTimer = new Timer(1000, e -> {

            timeLeft--;

            int minutes = timeLeft / 60;
            int seconds = timeLeft % 60;

            timerLabel.setText(
                String.format("Time Left: %02d:%02d", minutes, seconds)
            );

            if (timeLeft <= 0) {
                finishExam();
            }
        });
        submitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to submit the exam?",
                "Confirm Submission",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                finishExam();
            }
        });
        nextButton.addActionListener(e -> {

            if (questionNumber == 1) {

                answer1 = getSelectedAnswer();

                questionNumber = 2;
                previousButton.setEnabled(true);

                question.setText("Q2. Which keyword is used to create an object in Java?");

                option1.setText("class");
                option2.setText("new");
                option3.setText("static");
                option4.setText("void");

                selectSavedAnswer(answer2);

            
            }
        });

        examTimer.start();

        setLocationRelativeTo(null);
        setVisible(true);

    }
	public int getSelectedAnswer() {

	    if (option1.isSelected()) return 1;
	    if (option2.isSelected()) return 2;
	    if (option3.isSelected()) return 3;
	    if (option4.isSelected()) return 4;

	    return 0;
	}

	public void selectSavedAnswer(int answer) {

	    options.clearSelection();

	    if (answer == 1) option1.setSelected(true);
	    if (answer == 2) option2.setSelected(true);
	    if (answer == 3) option3.setSelected(true);
	    if (answer == 4) option4.setSelected(true);
	}
	
	public void finishExam() {

	    if (examFinished) {
	        return;
	    }

	    examFinished = true;
	    examTimer.stop();

	    if (questionNumber == 1) {
	        answer1 = getSelectedAnswer();
	    } else {
	        answer2 = getSelectedAnswer();
	    }

	    score = 0;

	    if (answer1 == 2) {
	        score++;
	    }

	    if (answer2 == 2) {
	        score++;
	    }

	    new ResultFrame(score, answer1, answer2, totalTime - timeLeft);
	    dispose();
	}
	    
    public static void main(String[] args) {
    	
        new ExamFrame();
    }
}