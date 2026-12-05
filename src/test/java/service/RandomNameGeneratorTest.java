package service;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class RandomNameGeneratorTest {
    @Test
    void generatedNameIsNotBlank() {
        assertFalse(new RandomNameGenerator().generateName().isBlank());
    }
    @Test
    void sameSeedGivesSameName() {
        String a = new RandomNameGenerator(new Random(1)).generateName();
        String b = new RandomNameGenerator(new Random(1)).generateName();
        assertEquals(a, b);
    }
    @Test
    void aiPlayersUseGivenName() {
        assertEquals("Нео (Легкий)", new RandomAIPlayer("Нео (Легкий)").getName());
        assertEquals("Ада (Тяжкий)", new WinningStrategyAIPlayer("Ада (Тяжкий)").getName());
    }
}