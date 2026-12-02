package service;

import interfaces.GameDisplay;
import interfaces.Player;
import model.GameState;

public class HumanPlayer implements Player {
    private final String name;
    private final GameDisplay display;

    public HumanPlayer(String name, GameDisplay display) {
        this.name = name;
        this.display = display;
    }

    public HumanPlayer(GameDisplay display) {
        this("Гравець", display);
    }

    @Override
    public int takeSticks(GameState state) {
        int maxAllowed = Math.min(state.getMaxTake(), state.getSticksLeft());
        return display.askMove(maxAllowed);
    }

    @Override
    public String getName() {
        return name;
    }
}