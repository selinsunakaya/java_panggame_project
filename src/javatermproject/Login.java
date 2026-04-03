package javatermproject;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class Login extends JPanel{
	JTextField username;
	JTextField password;
	public Login() {
		JFrame f=new JFrame();
		JPanel p=new JPanel();
		JLabel label= new JLabel("Username:");
		username=new JTextField(100);
		f.setSize(1100,500);
		f.setLocationRelativeTo(null);
		f.add(p);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLabel labell= new JLabel("Password:");
		password =new JTextField(100);
		JButton login=new JButton("LOGIN");
		p.add(username);
		p.add(label);
		p.add(labell);
		p.add(password);
		p.add(login);
		login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent i) {
				String usernamee=username.getText().trim();
				String passwordd=password.getText().trim();
				if(checkUserInFile(usernamee,passwordd)) {
					Firstlevel startgame=new Firstlevel();
					startgame.setVisible(true);
				}
				else {
					Register register=new Register();
					register.setVisible(true);
					
				}
			}
		});
		      
	}
	public static boolean checkUserInFile(String username, String password) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader("info.txt"));
			String line;
			String userData = username + ":" + password;
			while ((line = reader.readLine()) != null) {
				if (line.trim().equals(userData)) {
					reader.close();
					return true;
				}
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}
	
}
