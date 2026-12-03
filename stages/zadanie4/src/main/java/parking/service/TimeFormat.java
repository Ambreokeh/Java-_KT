package parking.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Единый формат вывода даты и времени: 01.01.2027 08:00:00 */
public class TimeFormat {

    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public static String format(LocalDateTime time) {
        return time.format(DATE_TIME);
    }
}
