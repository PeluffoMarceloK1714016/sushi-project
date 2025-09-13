
public class Player {
	private PlayerDeck playerDeck;
	
	public Player() {
		Config.numPlayers++;
		playerDeck = new PlayerDeck();
	}
	
}
