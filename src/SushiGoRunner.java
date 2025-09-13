import java.util.*;

public class SushiGoRunner {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Welcome to Sushi Go! To get started playing, please enter the number of players: ");
		Config.numPlayers = sc.nextInt();
		Config.players = new Player[Config.numPlayers];
		
		for (int i = 0; i < Config.numPlayers - 1; i++) {
			Config.players[i] = new Player();
		}

		
		
		//start game loop
		while (Config.playing) {
			
		}
		

		sc.close();
	}

}
