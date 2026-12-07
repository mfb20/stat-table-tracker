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

    // builds the whole table
    public String formatTable() {
        if (records.isEmpty()) {
            return "No records yet.";
        }

        // turn every cell into text, so we can find the longest one
        ArrayList<String[]> rows = new ArrayList<>();
        rows.add(headerRow());
        for (Record record : records) {
            rows.add(recordRow(record));
        }

        int[] widths = new int[rows.get(0).length];
        for (String[] row : rows) {
            for (int col = 0; col < row.length; col++) {
                widths[col] = Math.max(widths[col], row[col].length());
            }
        }

        StringBuilder table = new StringBuilder();
        for (int r = 0; r < rows.size(); r++) {
            String[] row = rows.get(r);
            for (int col = 0; col < row.length; col++) {
                table.append(String.format("%-" + widths[col] + "s  ", row[col]));
            }
            table.append("\n");

            // dashed lines
            if (r == 0) {
                int totalWidth = 0;
                for (int width : widths) {
                    totalWidth += width + 2;
                }
                table.append("-".repeat(totalWidth)).append("\n");
            }
        }
        return table.toString();
    }

    private String[] headerRow() {
        if (includeNames) {
            String[] header = new String[categories.length + 1];
            header[0] = "Name";
            for (int i = 0; i < categories.length; i++) {
                header[i + 1] = categories[i];
            }
            return header;
        }
        return categories;
    }

    private String[] recordRow(Record record) {
        double[] stats = record.getStats();
        int offset = includeNames ? 1 : 0;
        String[] row = new String[stats.length + offset];

        if (includeNames) {
            row[0] = record.getName();
        }
        for (int i = 0; i < stats.length; i++) {
            row[i + offset] = formatNumber(stats[i]);
        }
        return row;
    }

    // shows 350.0 as 350 but keeps real decimals like 12.5
    private String formatNumber(double value) {
        if (value == Math.floor(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }


}