package PR1.week06;

import javax.swing.*;

public class PokemonImageDisplayer {
	static void main(String[] args) {
		// Frame
		JFrame mainFrame = new JFrame("Pokemon Trainer");
		mainFrame.setSize(500, 500);
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setLocationRelativeTo(null);

		// Image
		PokemonPanel pm = new PokemonPanel("src/PR1/week06/images/pokemon_trainer.png");

		// Add image to frame
		mainFrame.add(pm);

		// Display frame
		mainFrame.setVisible(true);
	}
}
