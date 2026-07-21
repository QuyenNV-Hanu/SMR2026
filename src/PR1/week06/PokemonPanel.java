package PR1.week06;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class PokemonPanel extends JPanel {
	private BufferedImage pokemonImage;

	public PokemonPanel(String imagePath){
		setBackground(Color.WHITE);
		try{
			this.pokemonImage = ImageIO.read(new File(imagePath));
		}catch (Exception e){
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void paintComponent(Graphics g) {
		g.drawImage(this.pokemonImage, 174, 100, this);
	}
}
