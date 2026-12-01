package interfaces;
import model.GameState;
public interface GameRules {
    boolean isValidMove(int amount, GameState state);
    boolean isGameOver(GameState state);
}