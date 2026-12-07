import java.util.Scanner;
/**
 * Stat Table Tracker: a terminal app for building tables of stats
 * with custom categories and an optional name column.
 */


public class StatTableTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("This is Faris's Stat Tracker");
        System.out.println("Build a table with your own categories, add records, and keep your stats organized");

        int numCategories = askForNumber(scanner, "How many categories do you want to track? ");
        boolean includeNames = askYesNo(scanner, "Include a name column? (y/n): ");

        if (includeNames) {
            System.out.println("Your table will have " + numCategories + " categories plus a name column.");
        } else {
            System.out.println("Your table will have " + numCategories + " categories and no name column.");
        }
    }

    // keeps asking until the user enters a whole number that's 1 or more
    private static int askForNumber(Scanner scanner, String question) {
        while (true) {
            System.out.print(question);
            // using nextLine instead of nextInt because nextInt leaves the enter key behind
            String text = scanner.nextLine().trim();

            try {
                int num = Integer.parseInt(text);
                if (num >= 1) {
                    return num;
                }
                System.out.println("Number has to be at least 1.");
            } catch (NumberFormatException e) {
                System.out.println("That's not a whole number, try again.");
            }
        }
    }

    // keeps asking until the user says y/yes or n/no
    private static boolean askYesNo(Scanner scanner, String question) {
        while (true) {
            System.out.print(question);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}