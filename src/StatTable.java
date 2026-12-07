// holds the actual table
public class StatTable {
    private String[] categories;
    private boolean includeNames;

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
}