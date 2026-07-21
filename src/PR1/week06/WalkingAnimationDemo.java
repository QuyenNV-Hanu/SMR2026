package PR1.week06;

import javax.swing.*;

public class WalkingAnimationDemo {
	static void main(String[] args) {
		// Frame
		JFrame mainFrame = new JFrame("Sprite");
//		mainFrame.setSize(500, 500);
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setLocationRelativeTo(null);

		// Image
		WalkingAnimationPanel pm = new WalkingAnimationPanel("src/PR1/week06/images/sprites.png");

		// Add image to frame
		mainFrame.add(pm);

		// Display frame
		mainFrame.pack();
		mainFrame.setVisible(true);
	}
}
