package service;
import interfaces.GameRules;
import model.GameState;

public class StandardGameRules implements GameRules {
    @Override
    public boolean isValidMove(int amount, GameState state) {
        int maxAllowed = Math.min(state.getMaxTake(), state.getSticksLeft());
        return amount >= 1 && amount <= maxAllowed;
    }
    @Override
    public boolean isGameOver(GameState state) {
        return state.getSticksLeft() == 0;
    }
}