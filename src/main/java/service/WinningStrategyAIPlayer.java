package service;
import interfaces.Player;
import model.GameState;

public class WinningStrategyAIPlayer implements Player {
    @Override
    public int takeSticks(GameState state) {
        int take = (state.getSticksLeft() - 1) % (state.getMaxTake() + 1);
        return take == 0 ? 1 : take;
    }
    @Override
    public String getName() {
        return "Комп'ютер (Тяжкий)";
    }
}
