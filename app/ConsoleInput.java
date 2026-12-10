package app;

import java.math.BigDecimal;
import java.util.Scanner;

/** Validated console input. Re-prompts on bad input; never throws on typos. */
public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input closed");
        }
        return scanner.nextLine().trim();
    }

    /** Reads an int within [min, max], re-prompting until valid. */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("'" + line + "' is not a valid number.");
            }
        }
    }

    public String readNonEmpty(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty()) return line;
            System.out.println("Input cannot be empty.");
        }
    }

    /** Reads a positive BigDecimal (for discount values). */
    public BigDecimal readPositiveDecimal(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                BigDecimal value = new BigDecimal(line);
                if (value.signum() > 0) return value;
                System.out.println("Value must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("'" + line + "' is not a valid amount.");
            }
        }
    }
}
