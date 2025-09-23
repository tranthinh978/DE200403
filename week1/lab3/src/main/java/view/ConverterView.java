package view;

import java.util.Scanner;

public class ConverterView {
    private final Scanner sc = new Scanner(System.in);

    public void showMenu() {
        System.out.println("========= Change Base Number Program =========");
        System.out.println("1. Binary");
        System.out.println("2. Decimal");
        System.out.println("3. Hexadecimal");
    }

    public int getChoice(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int choice = Integer.parseInt(sc.nextLine().trim());
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
                System.out.println("Please choose 1-3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter number.");
            }
        }
    }

    public String getNumber(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public void showResult(String result) {
        System.out.println("Result: " + result);
    }

    public boolean askContinue() {
        System.out.print("Do you want to continue? (Y/N): ");
        String ans = sc.nextLine().trim().toUpperCase();
        return ans.equals("Y");
    }
}
