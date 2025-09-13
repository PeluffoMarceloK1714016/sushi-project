import java.util.ArrayList;

public class PlayerDeck {
    private ArrayList<Card> playerDeck;
    private int initialCapacity;

    public PlayerDeck() {
        initialCapacity = 9;
        playerDeck = new ArrayList<Card>(initialCapacity);
    }

}