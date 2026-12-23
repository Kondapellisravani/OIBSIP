package com.exam.system;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HistoryFrame extends JFrame {
public HistoryFrame() {
	setTitle("previous Exam Results");
	setSize(600,450);
	setLayout(new BorderLayout());
	getContentPane().setBackground(new Color(230, 240, 255));
	
	JLabel heading = new JLabel("PREVIOUS EXAM RESULTS");
	heading.setFont(new Font("Arial", Font.BOLD, 24));
	heading.setForeground(new Color(41, 76, 120));
	heading.setHorizontalAlignment(JLabel.CENTER);
	add(heading, BorderLayout.NORTH);
	
	JTextArea historyArea=new JTextArea();
	historyArea.setFont(new Font("Arial",Font.PLAIN,16));
	historyArea.setBackground(new Color(245,248,255));
	historyArea.setForeground(new Color(41,76,120));
	historyArea.setMargin(new Insets(15,15,15,15));
	historyArea.setEditable(false);
	try {
	    File file = new File("exam_results.txt");
	    Scanner scanner = new Scanner(file);

	    while(scanner.hasNextLine()) {

	        String line = scanner.nextLine().trim();


	        historyArea.append(line + "\n");
	    }

	    scanner.close();

	}
	catch (FileNotFoundException e) {
        historyArea.setText("No Previous Results Found!");
    }
	JButton backButton = new JButton("Back to Dashboard");
	backButton.setBackground(new Color(46, 204, 113));
	backButton.setForeground(Color.WHITE);
	add(backButton, BorderLayout.SOUTH);

	backButton.addActionListener(e -> {
	    new DashboardFrame();
	    dispose();
	});
    add(new JScrollPane(historyArea), BorderLayout.CENTER);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setVisible(true);
}
}