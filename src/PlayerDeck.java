import java.util.ArrayList;

public class PlayerDeck {
    private ArrayList<Card> playerDeck;

    public PlayerDeck() {
        switch (Config.numPlayers) {
            case 2:
                playerDeck = new ArrayList<Card>(10);
                break;
            case 3:
                playerDeck = new ArrayList<Card>(9);
                break;
            case 4:
                playerDeck = new ArrayList<Card>(8);
        }
    }

}