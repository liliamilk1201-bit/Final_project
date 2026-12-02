package service;
import model.GameState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RandomAIPlayerTest {
    private final StandardGameRules rules = new StandardGameRules();
    @Test
    void alwaysMakesValidMove() {
        RandomAIPlayer ai = new RandomAIPlayer();
        for (int sticks = 1; sticks <= 15; sticks++) {
            for (int i = 0; i < 50; i++) {
                GameState state = new GameState(sticks, 3);
                int move = ai.takeSticks(state);
                assertTrue(rules.isValidMove(move, state));
            }
        }
    }
}
