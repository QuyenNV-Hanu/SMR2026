package PR1.week06;

import javax.swing.*;
import java.awt.*;

public class RedCrossPanel extends JPanel {

	public RedCrossPanel(){
		setPreferredSize(new Dimension(450,  450));
		setBackground(Color.WHITE);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.RED);
		g.fillOval(0, 0, 450, 450);

		g.setColor(Color.WHITE);
		g.fillRect(175, 75, 100, 100);
		g.fillRect(175, 175, 100, 100);
		g.fillRect(175, 275, 100, 100);
		g.fillRect(75, 175, 100, 100);
		g.fillRect(275, 175, 100, 100);
	}
}
