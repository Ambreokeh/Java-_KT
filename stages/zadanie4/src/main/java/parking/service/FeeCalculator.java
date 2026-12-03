package parking.service;

import java.time.Duration;

public class FeeCalculator {

    private static final long FREE_SECONDS = 20 * 60;       // 20 минут
    private static final long HOUR_SECONDS = 60 * 60;       // 1 час
    private static final long HOURLY_LIMIT = 12 * HOUR_SECONDS; // 12 часов
    private static final long DAY_SECONDS = 24 * HOUR_SECONDS;  // 24 часа
    private static final int PRICE = 200;

    public static int calculate(Duration stay) {
        long seconds = stay.getSeconds();

        if (seconds <= FREE_SECONDS) {
            return 0;
        }
        if (seconds <= HOURLY_LIMIT) {
            return (int) ceilDiv(seconds, HOUR_SECONDS) * PRICE;
        }
        return (int) ceilDiv(seconds, DAY_SECONDS) * PRICE;
    }

    private static long ceilDiv(long a, long b) {
        return (a + b - 1) / b;
    }
}
