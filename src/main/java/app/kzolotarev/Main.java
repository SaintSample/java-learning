package app.kzolotarev;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Cat cat = new Cat(4, 5, "Барсик", "Рыжий");

        Scanner scanner = new Scanner(System.in);

        boolean shouldMove = true;

        Random randomizer = new Random();

        int steps = randomizer.nextInt(10, 800);

        for (int step = 1; step <= steps; step++) {
            switch (randomizer.nextInt(1, 4)) {
                case 1:
                    cat.moveForward();
                    break;
                case 2:
                    cat.moveBackward();
                    break;
                case 3:
                    cat.moveLeft();
                    break;
                case 4:
                    cat.moveRight();
                    break;
            }
        }

        while (shouldMove) {
            switch (scanner.nextLine().toLowerCase()) {
                case "w":
                    cat.moveForward();
                    break;
                case "s":
                    cat.moveBackward();
                    break;
                case "a":
                    cat.moveLeft();
                    break;
                case "d":
                    cat.moveRight();
                    break;
                case "0":
                    shouldMove = false;
                    break;
                default:
                    System.out.println("Неизвестная команда");
                    break;
            }
        }
    }
}
