package main;
import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
	
		JFrame window=new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Kjo ben qe faqja te hiqet kur klikojme x-in
		window.setResizable(false); //nuk mund te ndryshojme madhesine e faqes
		window.setTitle("New Realm");
		
		GamePanel gamePanel=new GamePanel();
		window.add(gamePanel);
		
		window.pack(); //causes this window to be sized to fit the preferred size&layout of its game panel
		
		window.setLocationRelativeTo(null);//kjo ben qe faqja te hapet ne center prandaj null location
		window.setVisible(true);
		
		gamePanel.setupGame();
		gamePanel.startGameThread();
	}
}
