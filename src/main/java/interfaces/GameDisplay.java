package interfaces;
import model.GameState;
public interface GameDisplay {
    void showWelcome();
    int askDifficulty();
    void showState(GameState state);
    int askMove(int maxAllowed);
    void showMove(String playerName, int taken);
    void showWinner(String winnerName);
    void showError(String message);
}
