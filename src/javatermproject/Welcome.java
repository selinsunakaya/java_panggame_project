package javatermproject;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class Welcome extends JPanel{
	public Welcome() {
		JFrame fr=new JFrame();
		fr.setLayout(new GridLayout(3,2));
		fr.setSize(1100,500);
		fr.setLocationRelativeTo(null);
		JPanel pnl=new JPanel();
		ImageIcon icon= new ImageIcon("login.png");
		JLabel picture= new JLabel(icon);
		JLabel lb=new JLabel("PANG");
		lb.setFont(new Font("Dialog",Font.BOLD,120));
		lb.setHorizontalTextPosition(JLabel.CENTER);
		lb.setVerticalTextPosition(JLabel.CENTER);
		lb.setForeground(Color.WHITE);
		JButton buttonn=new JButton("SIGN UP");
		JButton button2=new JButton("SIGN IN");
		button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent m) {
				Login signin= new Login();
				signin.setVisible(true);
				
			}
		});
		buttonn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				Register login=new Register();
				login.setVisible(true);
			}
		});
		fr.setVisible(true);
		fr.add(pnl);
		pnl.add(button2);
		pnl.add(lb);
		pnl.add(buttonn);
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	
}
