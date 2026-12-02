package service;

import model.GameState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WinningStrategyAIPlayerTest {

    private final WinningStrategyAIPlayer ai = new WinningStrategyAIPlayer();
    @Test
    void takesCorrectNumberFromWinningFormula() {
        assertEquals(2, ai.takeSticks(new GameState(15, 3)));
        assertEquals(3, ai.takeSticks(new GameState(4, 3)));
    }
    @Test
    void takesOneWhenInLosingPosition() {
        assertEquals(1, ai.takeSticks(new GameState(13, 3)));
        assertEquals(1, ai.takeSticks(new GameState(1, 3)));
    }
    @Test
    void alwaysMakesValidMove() {
        StandardGameRules rules = new StandardGameRules();
        for (int sticks = 1; sticks <= 15; sticks++) {
            GameState state = new GameState(sticks, 3);
            assertTrue(rules.isValidMove(ai.takeSticks(state), state));
        }
    }
}
