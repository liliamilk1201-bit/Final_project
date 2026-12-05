import interfaces.GameDisplay;
import interfaces.GameRules;
import interfaces.NameGenerator;
import interfaces.Player;
import model.GameState;
import service.ConsoleGameDisplay;
import service.GameController;
import service.HumanPlayer;
import service.RandomAIPlayer;
import service.RandomNameGenerator;
import service.StandardGameRules;
import service.WinningStrategyAIPlayer;

public class Main {
    public static void main(String[] args) {
        GameDisplay display = new ConsoleGameDisplay();
        GameRules rules = new StandardGameRules();
        NameGenerator nameGenerator = new RandomNameGenerator();

        GameState state = new GameState(15, 3);

        display.showWelcome();
        String playerName = display.askPlayerName();
        String aiName = nameGenerator.generateName();

        Player ai;
        while (true) {
            int difficulty = display.askDifficulty();
            if (difficulty == 1) {
                ai = new RandomAIPlayer(aiName + " (Легкий)");
                break;
            } else if (difficulty == 2) {
                ai = new WinningStrategyAIPlayer(aiName + " (Тяжкий)");
                break;
            } else {
                display.showError("Оберіть 1 або 2.");
            }
        }

        Player human = new HumanPlayer(playerName, display);

        GameController controller = new GameController(state, rules, display, human, ai);
        controller.play();
    }
}