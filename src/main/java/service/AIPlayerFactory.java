package service;

import interfaces.GameDisplay;
import interfaces.Player;

public class AIPlayerFactory {

    public static Player createAI(GameDisplay display) {
        while (true) {
            int difficulty = display.askDifficulty();
            if (difficulty == 1) {
                return new RandomAIPlayer();
            } else if (difficulty == 2) {
                return new WinningStrategyAIPlayer();
            } else {
                display.showError("Оберіть 1 або 2.");
            }
        }
    }
}