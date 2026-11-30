
package medicarex.util;

import java.util.Scanner;

public class InputValidator {

    // Read an integer safely
    public static int readInt(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid number.");
            }
        }
    }

    // Read a decimal number safely
    public static double readDouble(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            String input = sc.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid amount.");
            }
        }
    }

    // Read non-empty text
    public static String readString(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }
}
