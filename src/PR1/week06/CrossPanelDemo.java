package PR1.week06;

import javax.swing.*;
import java.awt.*;

public class CrossPanelDemo {
	static void main(String[] args) {
		// Create frame
		JFrame mainFrame = new JFrame("Java Graphics");
		// Frame settings
		mainFrame.setSize(500, 500);


		// Create panels
		RedCrossPanel rcp = new RedCrossPanel();

		// Create components
		// Add components to panels
		// Add panels to frame
		mainFrame.add(rcp);

		// set frame's visibility
		mainFrame.pack();
		mainFrame.setLocationRelativeTo(null);
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setVisible(true);
	}
}
