import interfaces.GameDisplay;
import interfaces.GameRules;
import interfaces.NameGenerator;
import interfaces.Player;
import model.GameState;
import service.AIPlayerFactory;
import service.ConsoleGameDisplay;
import service.GameController;
import service.HumanPlayer;
import service.RandomAIPlayer;
import service.RandomNameGenerator;
import service.StandardGameRules;

public class Main {
    public static void main(String[] args) {
        GameDisplay display = new ConsoleGameDisplay();
        GameRules rules = new StandardGameRules();
        NameGenerator nameGenerator = new RandomNameGenerator();

        GameState state = new GameState(15, 3);

        display.showWelcome();
        String playerName = display.askPlayerName();
        String aiName = nameGenerator.generateName();

        Player ai = AIPlayerFactory.createAI(display);
        Player human = new HumanPlayer(playerName, display);

        GameController controller = new GameController(state, rules, display, human, ai);
        controller.play();
    }
}