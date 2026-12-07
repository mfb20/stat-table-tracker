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
        String[] categoryNames = askForCategoryNames(scanner, numCategories);

        StatTable table = new StatTable(categoryNames, includeNames);

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1) Add record");
            System.out.println("2) View table");
            System.out.println("3) Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    askForRecord(scanner, table);
                    break;
                case "2":
                    System.out.println();
                    System.out.println(table.formatTable());
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Please pick 1, 2, or 3.");
            }
        }

        scanner.close();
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
    // keeps asking until the number of names typed matches numCategories
    private static String[] askForCategoryNames(Scanner scanner, int numCategories) {
        while (true) {
            System.out.print("Enter your " + numCategories + " category names separated by spaces: ");
            String text = scanner.nextLine().trim();

            // splitting an empty string gives one empty name instead of zero, so catch it first
            if (text.isEmpty()) {
                System.out.println("You didn't type any names.");
                continue;
            }

            // \\s+ means one or more spaces, so double spaces don't create blank names
            String[] names = text.split("\\s+");
            if (names.length == numCategories) {
                return names;
            }
            System.out.println("You typed " + names.length + " names but need " + numCategories + ".");
        }
    }

    // asks for a record and adds it or returns an error. 
    private static void askForRecord(Scanner scanner, StatTable table) {
        System.out.println("Enter the record as: " + table.columnList());
        System.out.print("> ");
        String line = scanner.nextLine().trim();

        try {
            table.addRecord(table.parseRecord(line));
            System.out.println("Added.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}