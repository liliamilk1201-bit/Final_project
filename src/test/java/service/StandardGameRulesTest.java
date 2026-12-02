package service;

import model.GameState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StandardGameRulesTest {
    private final StandardGameRules rules = new StandardGameRules();
    @Test
    void moveWithinLimitIsValid() {
        GameState state = new GameState(15, 3);
        assertTrue(rules.isValidMove(1, state));
        assertTrue(rules.isValidMove(3, state));
    }
    @Test
    void zeroOrNegativeMoveIsInvalid() {
        GameState state = new GameState(15, 3);
        assertFalse(rules.isValidMove(0, state));
        assertFalse(rules.isValidMove(-1, state));
    }
    @Test
    void moveAboveMaxTakeIsInvalid() {
        GameState state = new GameState(15, 3);
        assertFalse(rules.isValidMove(4, state));
    }
    @Test
    void moveAboveSticksLeftIsInvalid() {
        GameState state = new GameState(2, 3);
        assertFalse(rules.isValidMove(3, state));
        assertTrue(rules.isValidMove(2, state));
    }
    @Test
    void gameIsOverOnlyWhenNoSticksLeft() {
        GameState state = new GameState(1, 3);
        assertFalse(rules.isGameOver(state));
        state.removeSticks(1);
        assertTrue(rules.isGameOver(state));
    }
}
