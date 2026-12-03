package parking.service;

import java.time.Duration;
import java.time.LocalDateTime;

public class SimClock {

    public static final LocalDateTime START = LocalDateTime.of(2027, 1, 1, 8, 0, 0);
    private static final int SPEED = 60; // во сколько раз учебное время быстрее

    private final long startNanos = System.nanoTime();
    private long extraSeconds = 0; // сюда добавляется "перемотка" для проверки длинных стоянок

    public LocalDateTime now() {
        long realMillis = (System.nanoTime() - startNanos) / 1_000_000;
        long simSeconds = realMillis * SPEED / 1000 + extraSeconds;
        return START.plusSeconds(simSeconds);
    }
    
    public void skip(Duration duration) {
        extraSeconds += duration.getSeconds();
    }
}
