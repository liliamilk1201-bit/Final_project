package service;

import interfaces.NameGenerator;
import java.util.Scanner;

public class HumanConsoleNameGenerator implements NameGenerator {
    private final Scanner scanner;

    public HumanConsoleNameGenerator() {
        this(new Scanner(System.in));
    }

    public HumanConsoleNameGenerator(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public String getName() {
        System.out.print("Введіть ваше ім'я: ");
        String name = scanner.nextLine().trim();
        return name.isEmpty() ? "Гравець" : name;
    }
}