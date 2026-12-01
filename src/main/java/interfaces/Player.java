package interfaces;
import model.GameState;
public interface Player {
    int takeSticks(GameState state);
    String getName();
}