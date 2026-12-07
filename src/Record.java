// one row in the table
public class Record {
    private String name;
    private double[] stats;

    // name is "" when the table has no name column
    public Record(String name, double[] stats) {
        this.name = name;
        this.stats = stats;
    }

    public String getName() {
        return name;
    }

    public double[] getStats() {
        return stats;
    }
}