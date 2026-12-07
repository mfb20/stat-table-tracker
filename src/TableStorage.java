import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// saves a table to a text file
// line 1: names = true or false
// line 2: category names separated by spaces
// every line after is written the same way the user types it
public class TableStorage {

    public static void save(StatTable table, Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("names=" + table.hasNames());
        lines.add(String.join(" ", table.getCategories()));

        for (Record record : table.getRecords()) {
            lines.add(recordToLine(record, table.hasNames()));
        }

        Files.write(file, lines);
    }

    public static StatTable load(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        if (lines.size() < 2) {
            throw new IllegalArgumentException("the file is missing its setup lines.");
        }

        boolean includeNames;
        String namesLine = lines.get(0).trim();
        if (namesLine.equals("names=true")) {
            includeNames = true;
        } else if (namesLine.equals("names=false")) {
            includeNames = false;
        } else {
            throw new IllegalArgumentException("line 1 should be names=true or names=false.");
        }

        String categoryLine = lines.get(1).trim();
        if (categoryLine.isEmpty()) {
            throw new IllegalArgumentException("line 2 has no category names.");
        }
        StatTable table = new StatTable(categoryLine.split("\\s+"), includeNames);

        // skip a bad record instead of failing the whole load, so one typo doesn't lose every other record
        for (int i = 2; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                table.addRecord(table.parseRecord(line));
            } catch (IllegalArgumentException e) {
                // printing here because returning the table and a list of warnings would need two return values
                System.out.println("Skipped line " + (i + 1) + " of the save file: " + e.getMessage());
            }
        }

        return table;
    }

    private static String recordToLine(Record record, boolean includeNames) {
        List<String> parts = new ArrayList<>();
        if (includeNames) {
            parts.add(record.getName());
        }
        for (double stat : record.getStats()) {
            parts.add(String.valueOf(stat));
        }
        return String.join(", ", parts);
    }
}