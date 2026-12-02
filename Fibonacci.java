/*
 * This program reads term numbers from input.txt and writes
 * each term number and its Fibonacci value to output.txt.
 *
 * @author  Shem Irekpita
 * @version 1.0
 * @since   2026-12-02
 */

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * This is the Fibonacci program.
 */
final class Fibonacci {

    /**
     * Largest term allowed, since recursion is slow for big values.
     */
    private static final int MAX_TERM = 40;

    /**
     * Prevent instantiation.
     * Throw an exception if this is ever called.
     *
     * @throws IllegalStateException if called
     */
    private Fibonacci() {
        throw new IllegalStateException("Cannot be instantiated");
    }

    /**
     * Recursively calculates the nth Fibonacci term.
     *
     * @param term the term number (starting at 0)
     * @return the value of the nth term
     */
    static int recFib(final int term) {
        final int result;
        if (term == 0) {
            result = 0;
        } else if (term == 1) {
            result = 1;
        } else {
            result = recFib(term - 1) + recFib(term - 2);
        }
        return result;
    }

    /**
     * The starting main() function.
     *
     * @param args No args will be used
     * @throws IOException if a file cannot be read or written
     */
    public static void main(final String[] args) throws IOException {
        final File input = new File("input.txt");
        try (Scanner reader = new Scanner(input);
             PrintWriter writer = new PrintWriter("output.txt")) {

            while (reader.hasNextLine()) {
                final String line = reader.nextLine().trim();

                if (line.isEmpty()) {
                    writer.println("Error: blank line");
                    continue;
                }

                try {
                    final int term = Integer.parseInt(line);
                    if (term < 0) {
                        writer.println("Error: term cannot be negative");
                    } else if (term > MAX_TERM) {
                        writer.println("Error: term must be " + MAX_TERM
                                       + " or less");
                    } else {
                        writer.println(term + "  " + recFib(term));
                    }
                } catch (NumberFormatException exception) {
                    writer.println("Error: invalid input");
                }
            }
        }
    }
}
