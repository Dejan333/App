import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

public class User extends JFrame implements ActionListener,KeyListener{
	JButton exit;
	JTextField name;
	JPasswordField pass;
	JButton submit;
User(){
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setSize(200,150);
	this.setUndecorated(true);
	this.setLayout(new BorderLayout());
	this.setLocationRelativeTo(null);
	JLabel nn=new JLabel("Username");
	JLabel pp=new JLabel("Password");
	
	JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // button centered
    exit = new JButton("Exit");
    exit.setFocusable(false);
    exit.addActionListener(this);
    submit=new JButton("Submit");
    submit.setFocusable(false);
    submit.addActionListener(this);
   
    
    
    JPanel upperPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
    name=new JTextField(15);
    pass=new JPasswordField(15);
    pass.addKeyListener(this);
    name.addKeyListener(this);
    upperPanel.add(nn);
    upperPanel.add(name);
    upperPanel.add(pp);
    upperPanel.add(pass);
    bottomPanel.add(submit);
    bottomPanel.add(exit);

    this.add(upperPanel,BorderLayout.CENTER);
	this.add(bottomPanel,BorderLayout.SOUTH);	
	this.setVisible(true);

}
@Override
public void actionPerformed(ActionEvent e) {
	if(e.getSource()==exit) {
		this.dispose();
	}
	if(e.getSource()==submit) {
		String user=name.getText();
		String word=new String(pass.getPassword());
		if(user.equals("admin")&& word.equals("admin")) {
			new App();
			this.dispose();
		}
		else {
			JOptionPane.showMessageDialog(this, "Wrong username or password");
		}
		
	}
	
}
@Override
public void keyTyped(KeyEvent e) {
	// TODO Auto-generated method stub
	
}
@Override
public void keyPressed(KeyEvent e) {
	if(e.getKeyCode()==KeyEvent.VK_ENTER) {
		submit.doClick();
	}
	
}
@Override
public void keyReleased(KeyEvent e) {
	// TODO Auto-generated method stub
	
}
}
