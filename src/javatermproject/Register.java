package javatermproject;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class Register extends JPanel {
	public static boolean loggedIn=false;
	JFrame frame=new JFrame();
	JLabel label= new JLabel("Name");
	JLabel label2=new JLabel("Password");
	JPanel panel= new JPanel();
	JTextField name;
	JTextField password;
	public Register() {
		setBackground(Color.LIGHT_GRAY);
		password =new JTextField(100);
		name=new JTextField(100);
		frame.setLayout(new GridLayout(3,2));
		frame.setSize(500, 400);
		frame.add(panel);
		panel.add(label);
		panel.add(name);
		panel.add(label2);
		JLabel empty1= new JLabel();
		panel.add(empty1);
		panel.add(password);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JButton button1= new JButton("Login");
		JLabel empty= new JLabel();
		panel.add(empty);
		panel.add(button1);
		button1.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				allusersfile();
				loggedIn=true;
				New p= new New();
			}
		});
		frame.setVisible(true);
		JButton button2= new JButton("Help");
		panel.add(button2);
		
		
	}
	private void allusersfile() {
		String names= name.getText();
		String passwords= password.getText();
		try {
			FileWriter file=new FileWriter("info.txt",true);
			BufferedWriter bufferedwriter=new BufferedWriter(file);
			bufferedwriter.write(names+":"+passwords);
			bufferedwriter.newLine();
			bufferedwriter.close();
			JOptionPane.showMessageDialog(panel,"registered");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
}


