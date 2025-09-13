import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Card {
    private String fileName;
    private BufferedImage image;

    public Card(String fn) {
        fileName = fn;
        try {
            image = ImageIO.read(Card.class.getResource("sushiImage/" + fileName));
        } catch (Exception e) {
            System.out.println("Card Image rendering FAILED!");
            System.exit(1);
        }
    }

    
}
