package parking.service;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Учебные часы.
 * Старт: 01.01.2027 08:00:00. 1 реальная секунда = 1 учебная минута (x60).
 * Время считается от момента запуска, поэтому часы никогда не "стоят",
 * что бы ни делал пользователь (в том числе при перетаскивании машин).
 */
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

    /** Перемотка вперёд - нужна только для проверки на защите. */
    public void skip(Duration duration) {
        extraSeconds += duration.getSeconds();
    }
}
