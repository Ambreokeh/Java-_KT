package parking.model;

public class Statistics {

    private int entriesToday;
    private int exitsToday;
    private int revenueToday;
    private int revenueTotal;

    public void addEntry() {
        entriesToday++;
    }

    public void addExit(int fee) {
        exitsToday++;
        revenueToday += fee;
        revenueTotal += fee;
    }

    public void resetDay() {
        entriesToday = 0;
        exitsToday = 0;
        revenueToday = 0;
    }

    public int getEntriesToday() { return entriesToday; }
    public int getExitsToday() { return exitsToday; }
    public int getRevenueToday() { return revenueToday; }
    public int getRevenueTotal() { return revenueTotal; }
}
