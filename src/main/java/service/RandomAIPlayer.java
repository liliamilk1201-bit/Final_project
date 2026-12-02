package service;
import interfaces.Player;
import model.GameState;
import java.util.Random;

public class RandomAIPlayer implements Player {
    private final Random random;
    public RandomAIPlayer() {
        this(new Random());
    }
    public RandomAIPlayer(Random random) {
        this.random = random;
    }
    @Override
    public int takeSticks(GameState state) {
        int max = Math.min(state.getMaxTake(), state.getSticksLeft());
        return 1 + random.nextInt(max);
    }
    @Override
    public String getName() {
        return "Комп'ютер (Легкий)";
    }
}
