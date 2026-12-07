import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
* Stat Table Tracker: a terminal app for building tables of stats
* with custom categories and an optional name column.
*/

public class StatTableTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Path saveFile = Path.of("stats.txt");

        System.out.println("This is Faris's Stat Tracker");
        System.out.println("Build a table with your own categories, add records, and keep your stats organized.");

        StatTable table = null;

        if (Files.exists(saveFile) && askYesNo(scanner, "Found a saved table. Load it? (y/n): ")) {
            try {
                table = TableStorage.load(saveFile);
                System.out.println("Loaded " + table.getRecords().size() + " records.");
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Couldn't load the save file: " + e.getMessage());
                System.out.println("Starting a new table instead.");
            }
        }

        // either there was no save, the user said no, or loading failed
        if (table == null) {
            table = createNewTable(scanner);
        }

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1) Add record");
            System.out.println("2) View table");
            System.out.println("3) Save table");
            System.out.println("4) Exit");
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
                    saveTable(table, saveFile);
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Please pick 1, 2, 3, or 4.");
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    // runs the setup questions and builds an empty table from the answers
    private static StatTable createNewTable(Scanner scanner) {
        int numCategories = askForNumber(scanner, "How many categories do you want to track? ");
        boolean includeNames = askYesNo(scanner, "Include a name column? (y/n): ");
        String[] categoryNames = askForCategoryNames(scanner, numCategories);
        return new StatTable(categoryNames, includeNames);
    }

    private static void saveTable(StatTable table, Path saveFile) {
        try {
            TableStorage.save(table, saveFile);
            System.out.println("Saved " + table.getRecords().size() + " records to " + saveFile + ".");
        } catch (IOException e) {
            System.out.println("Couldn't save: " + e.getMessage());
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