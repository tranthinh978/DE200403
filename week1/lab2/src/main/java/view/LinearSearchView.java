package view;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearchView {
    private final Scanner sc = new Scanner(System.in);

    public int getInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter an integer.");
            }
        }
    }

    public void displayArray(int[] arr) {
        System.out.println("Array: " + Arrays.toString(arr));
    }

    public void displayResult(int target, int[] positions) {
        if (positions.length == 0) {
            System.out.println("Number " + target + " not found in array.");
        } else {
            for (int pos : positions) {
                System.out.println("Found " + target + " at index: " + pos);
            }
        }
    }
}
