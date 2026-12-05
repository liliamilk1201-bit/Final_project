package interfaces;
import model.GameState;
public interface GameDisplay {
    void showWelcome();
    default String askPlayerName() {return "Гравець";} // додано: запит імені гравця (default, щоб не ламати існуючі реалізації)
    int askDifficulty();
    void showState(GameState state);
    int askMove(int maxAllowed);
    void showMove(String playerName, int taken);
    void showWinner(String winnerName);
    void showError(String message);
}
