package service;
import interfaces.Player;
import model.GameState;
import java.util.Random;

public class RandomAIPlayer implements Player {
    private final Random random;
    private final String name;
    public RandomAIPlayer() {
        this(new Random(), "Комп'ютер (Легкий)");
    }
    public RandomAIPlayer(String name){
        this(new Random(), name);
    }
    public RandomAIPlayer(Random random) {
        this( random, "Комп'ютер (Легкий)");
    }
    public RandomAIPlayer(Random random, String name) {
        this.random = random;
        this.name = name;
    }
    @Override
    public int takeSticks(GameState state) {
        int max = Math.min(state.getMaxTake(), state.getSticksLeft());
        return 1 + random.nextInt(max);
    }
    @Override
    public String getName() {
        return name;
    }
}
