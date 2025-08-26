import java.awt.BorderLayout;

import javax.swing.JFrame;

public class App extends JFrame{
	App(){
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setSize(200,150);
	this.setLayout(new BorderLayout());
	this.setLocationRelativeTo(null);
	this.setVisible(true);
}
}
