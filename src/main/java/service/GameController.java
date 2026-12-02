package service;

import interfaces.GameDisplay;
import interfaces.GameRules;
import interfaces.Player;
import model.GameState;

public class GameController {
    private final GameState state;
    private final GameRules rules;
    private final GameDisplay display;
    private final Player player1;
    private final Player player2;

    public GameController(GameState state, GameRules rules, GameDisplay display, Player player1, Player player2) {
        this.state = state;
        this.rules = rules;
        this.display = display;
        this.player1 = player1;
        this.player2 = player2;
    }

    public void play() {
        Player currentPlayer = player1;
        Player otherPlayer = player2;

        while (!rules.isGameOver(state)) {
            display.showState(state);

            int move;
            while (true) {
                move = currentPlayer.takeSticks(state);
                if (rules.isValidMove(move, state)) {
                    break;
                }
                display.showError("Неприпустимий хід! Спробуйте ще раз.");
            }

            state.removeSticks(move);
            display.showMove(currentPlayer.getName(), move);

            if (rules.isGameOver(state)) {
                display.showWinner(otherPlayer.getName());
                break;
            }

            Player temp = currentPlayer;
            currentPlayer = otherPlayer;
            otherPlayer = temp;
        }
    }
}