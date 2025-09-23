package view;

import java.util.List;
import java.util.Scanner;

public class EquationView {
    private final Scanner sc = new Scanner(System.in);

    public void showMenu() {
        System.out.println("========= Equation Program =========");
        System.out.println("1. Calculate Superlative Equation");
        System.out.println("2. Calculate Quadratic Equation");
        System.out.println("3. Exit");
    }

    public int getChoice() {
        while (true) {
            try {
                System.out.print("Please choose an option: ");
                int choice = Integer.parseInt(sc.nextLine().trim());
                if (choice >= 1 && choice <= 3) return choice;
                System.out.println("Choice must be 1-3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter again.");
            }
        }
    }

    public float getFloat(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Float.parseFloat(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Enter again.");
            }
        }
    }

    public void showResultEquation(List<Float> result) {
        if (result == null) {
            System.out.println("No solution.");
        } else if (result.isEmpty()) {
            System.out.println("Infinite solutions.");
        } else {
            if (result.size() == 1) {
                System.out.println("Solution: x = " + result.get(0));
            } else {
                System.out.println("Solution: x1 = " + result.get(0) + " and x2 = " + result.get(1));
            }
        }
    }

    public void showNumbers(List<Float> numbers, String label) {
        if (numbers.isEmpty()) {
            System.out.println(label + ": none");
        } else {
            System.out.print(label + ": ");
            for (int i = 0; i < numbers.size(); i++) {
                System.out.print(numbers.get(i));
                if (i < numbers.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }
}
