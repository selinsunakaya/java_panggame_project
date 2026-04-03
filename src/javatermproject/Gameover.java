package javatermproject;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class Gameover extends JPanel{
	public Gameover() {
		JFrame fra=new JFrame();
		fra.setLayout(new GridLayout(3,2));
		fra.setSize(2000,500);
		fra.setLocationRelativeTo(null);
		JPanel pnl=new JPanel();
		JLabel bye=new JLabel("CONGRATULATIONS!");
		bye.setFont(new Font("Dialog",Font.BOLD,120));
		bye.setHorizontalTextPosition(JLabel.CENTER);
		bye.setVerticalTextPosition(JLabel.CENTER);
		pnl.add(bye);
		fra.setVisible(true);
		fra.add(pnl);
		fra.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	
}

