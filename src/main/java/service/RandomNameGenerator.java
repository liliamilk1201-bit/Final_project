package service;
import interfaces.NameGenerator;
import java.util.List;
import java.util.Random;

public class RandomNameGenerator implements NameGenerator {
    private static final List<String> NAMES = List.of("Алан", "Ада", "Нео", "Макс", "Роберт");
    private final Random random;
    public RandomNameGenerator() {
        this(new Random());
    }
    public RandomNameGenerator(Random random) {
        this.random = random;
    }
    @Override
    public String generateName() {
        return NAMES.get(random.nextInt(NAMES.size()));
    }
}
