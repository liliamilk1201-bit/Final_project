package service;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class RandomNameGeneratorTest {
    @Test
    void generatedNameIsNotBlank() {
        assertFalse(new RandomNameGenerator().getName().isBlank());
    }
    @Test
    void sameSeedGivesSameName() {
        String a = new RandomNameGenerator(new Random(1)).getName();
        String b = new RandomNameGenerator(new Random(1)).getName();
        assertEquals(a, b);
    }
    @Test
    void aiPlayersUseGivenName() {
        assertEquals("Нео (Легкий)", new RandomAIPlayer("Нео (Легкий)").getName());
        assertEquals("Ада (Тяжкий)", new WinningStrategyAIPlayer("Ада (Тяжкий)").getName());
    }
}