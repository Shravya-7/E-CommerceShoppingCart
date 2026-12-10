package app;

import java.util.Scanner;

public final class InputHelper {

    private InputHelper() {}

    public static int readInt(
            Scanner scanner,
            String prompt,
            int min,
            int max) {

        while (true) {
            try {
                System.out.print(prompt);

                int value =
                        Integer.parseInt(
                                scanner.nextLine().trim());

                if (value < min || value > max) {
                    System.out.println(
                            "Enter a number between "
                            + min + " and " + max);
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid number. Try again.");
            }
        }
    }
}
