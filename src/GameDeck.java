import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class GameDeck {
	Stack<Card> gameDeck;
	
	public GameDeck() {
		gameDeck = new Stack<Card>();
		fillGameDeck();
		shuffleGameDeck(gameDeck);
	}
	
	public void fillGameDeck() { // actually have the images
		addCards("Chopsticks.png", Config.numChopsticks);
		addCards("Dumplings.png", Config.numDumplings);
		addCards("Egg N.png", Config.numEggNigiri);
		addCards("Maki 1.png", Config.numOneMakiRolls);
		addCards("Pudding.png", Config.numPuddings);
		addCards("Salmon N.png", Config.numSalmonNigiri);
		addCards("Sashimi.png", Config.numSashimi);
		addCards("Squid N.png", Config.numSquidNigiri);
		addCards("Tempura.png", Config.numTempura);
		addCards("Maki 3.png", Config.numThreeMakiRolls);
		addCards("Maki 2.png", Config.numTwoMakiRolls);
		addCards("Wasabi.png", Config.numWasabi);
	}

	private void addCards(String imageName, int count) {
		for (int i = 0; i < count; i++) {
			gameDeck.push(new Card(imageName));
		}
	}

	public static void shuffleGameDeck(Stack<Card> stack) {
        // Convert stack to a list
        List<Card> list = stack;

        // Shuffle the list
        Collections.shuffle(list);

        // Clear the stack and push shuffled elements back
        stack.clear();
        for (Card element : list) {
            stack.push(element);
        }
    }

	public void distribute() {
		for (int i = 0; i < Config.)
	}
}
