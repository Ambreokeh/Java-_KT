package parking.model;

/**
 * Счётчики за текущие учебные сутки и выручка за весь запуск.
 */
public class Statistics {

    private int entriesToday;
    private int exitsToday;
    private int revenueToday;
    private int revenueTotal;

    public void addEntry() {
        entriesToday++;
    }

    /** Выручка относится к дате выезда, поэтому прибавляем её только при выезде. */
    public void addExit(int fee) {
        exitsToday++;
        revenueToday += fee;
        revenueTotal += fee;
    }

    /** Вызывается после 23:59: начинаем считать новые сутки с нуля. */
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
