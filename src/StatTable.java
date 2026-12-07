import java.util.ArrayList;

// holds the actual table
public class StatTable {
    private String[] categories;
    private boolean includeNames;
    private ArrayList<Record> records = new ArrayList<>();

    public StatTable(String[] categories, boolean includeNames) {
        this.categories = categories;
        this.includeNames = includeNames;
    }

    public String[] getCategories() {
        return categories;
    }

    public boolean hasNames() {
        return includeNames;
    }

    public ArrayList<Record> getRecords() {
        return records;
    }

    public void addRecord(Record record) {
        records.add(record);
    }

    // column names in order
    public String columnList() {
        String list = String.join(", ", categories);
        if (includeNames) {
            return "Name, " + list;
        }
        return list;
    }

    // turns a line into a record
    public Record parseRecord(String line) {
        String[] parts = line.split(",");

        int expected = categories.length;
        if (includeNames) {
            expected++;
        }
        if (parts.length != expected) {
            throw new IllegalArgumentException("Expected " + expected + " values separated by commas but got " + parts.length + ".");
        }

        String name = "";
        int firstStat = 0;
        if (includeNames) {
            name = parts[0].trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Name can't be blank.");
            }
            firstStat = 1;
        }

        double[] stats = new double[categories.length];
        for (int i = 0; i < categories.length; i++) {
            String value = parts[firstStat + i].trim();
            try {
                stats[i] = Double.parseDouble(value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("\"" + value + "\" isn't a number for " + categories[i] + ".");
            }
        }

        return new Record(name, stats);
    }
}