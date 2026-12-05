package service;

import interfaces.GameDisplay;
import model.GameState;

import java.util.Scanner;

public class ConsoleGameDisplay implements GameDisplay {
    private final Scanner scanner;

    public ConsoleGameDisplay() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void showWelcome() {
        System.out.println("= Вітаємо у грі Нім! =");
        System.out.println("Гравці по черзі беруть палички.");
    }

    // додано: реалізацію, HumanPlayer вже приймає ім'я в конструкторі, тому його не змінювала
    @Override
    public String askPlayerName() {
        System.out.print("Введіть ваше ім'я: ");
        String name = scanner.nextLine().trim();
        return name.isEmpty() ? "Гравець" : name;
    }

    @Override
    public int askDifficulty() {
        System.out.println("Оберіть складність бота:");
        System.out.println("1 - Легкий (випадкові ходи)");
        System.out.println("2 - Складний (виграшна стратегія)");
        return readInt("Ваш вибір (1 або 2): ");
    }

    @Override
    public void showState(GameState state) {
        System.out.println("\nЗалишилося паличок: " + state.getSticksLeft()
                + " | Максимум за хід: " + state.getMaxTake());
    }

    @Override
    public int askMove(int maxAllowed) {
        return readInt("Скільки паличок берете (від 1 до " + maxAllowed + ")? ");
    }

    @Override
    public void showMove(String playerName, int taken) {
        System.out.println(playerName + " бере паличок: " + taken);
    }

    @Override
    public void showWinner(String winnerName) {
        System.out.println("\nГру завершено! Переможець: " + winnerName);
    }

    @Override
    public void showError(String message) {
        System.out.println("Помилка: " + message);
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть ціле число.");
            }
        }
    }
}