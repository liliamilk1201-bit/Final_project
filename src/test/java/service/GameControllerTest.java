package service;

import interfaces.GameDisplay;
import interfaces.GameRules;
import interfaces.Player;
import model.GameState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
class GameControllerTest {

    static class StubPlayer implements Player {
        private final String name;
        private final int[] moves;
        private int index = 0;

        StubPlayer(String name, int... moves) {
            this.name = name;
            this.moves = moves;
        }

        @Override
        public int takeSticks(GameState state) {
            return moves[index++];
        }

        @Override
        public String getName() {
            return name;
        }
    }

    static class FakeGameDisplay implements GameDisplay {
        private String winnerName;
        private int errorCount = 0;

        @Override
        public void showWelcome() {}

        @Override
        public int askDifficulty() {
            return 1;
        }

        @Override
        public void showState(GameState state) {}

        @Override
        public int askMove(int maxAllowed) {
            return 1;
        }

        @Override
        public void showMove(String playerName, int taken) {}

        @Override
        public void showWinner(String winnerName) {
            this.winnerName = winnerName;
        }

        @Override
        public void showError(String message) {
            errorCount++;
        }

        String getWinnerName() {
            return winnerName;
        }

        int getErrorCount() {
            return errorCount;
        }
    }

    private final GameRules testRules = new GameRules() {
        @Override
        public boolean isValidMove(int amount, GameState state) {
            return amount >= 1 && amount <= state.getMaxTake() && amount <= state.getSticksLeft();
        }

        @Override
        public boolean isGameOver(GameState state) {
            return state.getSticksLeft() <= 0;
        }
    };

    @Test
    void playerOneWinsWhenPlayerTwoTakesLastStick() {
        GameState state = new GameState(5, 3);
        FakeGameDisplay display = new FakeGameDisplay();
        Player p1 = new StubPlayer("Гравець 1", 2, 1);
        Player p2 = new StubPlayer("Гравець 2", 1, 1);

        GameController controller = new GameController(state, testRules, display, p1, p2);
        controller.play();

        assertEquals("Гравець 1", display.getWinnerName());
        assertEquals(0, display.getErrorCount());
    }

    @Test
    void invalidMoveShowsErrorAndAsksAgain() {
        GameState state = new GameState(2, 3);
        FakeGameDisplay display = new FakeGameDisplay();
        Player p1 = new StubPlayer("Гравець 1", 0, 1);
        Player p2 = new StubPlayer("Гравець 2", 1);

        GameController controller = new GameController(state, testRules, display, p1, p2);
        controller.play();

        assertEquals(1, display.getErrorCount());
        assertEquals("Гравець 1", display.getWinnerName());
    }
}