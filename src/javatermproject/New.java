package javatermproject;
import javax.swing.*;
import java.awt.*;
public class New {
	public New() {
		if(Register.loggedIn==false) {
			new Register();
		}
		else {
			JFrame frr=new JFrame();
			frr.setSize(600,500);
			frr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			new Firstlevel();
		}
		
	}
}
