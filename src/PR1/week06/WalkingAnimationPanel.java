package PR1.week06;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class WalkingAnimationPanel extends JPanel {
	private final int NUMBER_OF_FRAMES = 3;
	private final int FRAME_WIDTH = 132;
	private final int FRAME_HEIGHT = 244;

	private BufferedImage[] frames = new BufferedImage[NUMBER_OF_FRAMES];
	private int currentFrame = 0;

	public WalkingAnimationPanel(String imagePath){
		setBackground(Color.WHITE);
		setPreferredSize(new Dimension(200, 300));
		try {
			BufferedImage sprites = ImageIO.read(new File(imagePath));

			// split images to frames
			for (int i = 0; i < NUMBER_OF_FRAMES; i++) {
				frames[i] = sprites.getSubimage(i*FRAME_WIDTH, 0, FRAME_WIDTH, FRAME_HEIGHT);
			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

		new Thread(() -> {
			while (true) {
				currentFrame = (currentFrame+1) % NUMBER_OF_FRAMES; // 0 - 1 - 2 - 0 - 1 - 2 - ...
				repaint();
				try{
					Thread.sleep(300);
				}catch (Exception e) {
					System.out.println(e.getMessage());
					break;
				}
			}
		}).start();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		if (frames[currentFrame] != null) {
//			g.drawImage(frames[currentFrame], 184, 128, this);
			g.drawImage(frames[currentFrame], 34, 28, this);
		}
	}
}
