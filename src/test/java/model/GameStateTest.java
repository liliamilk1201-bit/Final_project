package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class GameStateTest {

    @Test
    void constructorSetsInitialValues() {
        GameState state = new GameState(15, 3);
        assertEquals(15, state.getSticksLeft());
        assertEquals(3, state.getMaxTake());
    }
    @Test
    void removeSticksDecreasesSticksLeft() {
        GameState state = new GameState(15, 3);
        state.removeSticks(2);
        assertEquals(13, state.getSticksLeft());
    }
    @Test
    void maxTakeDoesNotChangeAfterRemoving() {
        GameState state = new GameState(15, 3);
        state.removeSticks(3);
        assertEquals(3, state.getMaxTake());
    }
}
