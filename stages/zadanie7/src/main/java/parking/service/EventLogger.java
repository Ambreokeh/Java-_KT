package parking.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Журнал событий: каждая строка сразу пишется в текстовый файл
 * и отправляется "слушателю" (окно сообщений на экране).
 * Каждый запуск создаёт НОВЫЙ файл в папке logs, старые не трогаются.
 */
public class EventLogger {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Path file;
    private final List<String> history = new ArrayList<>();
    private Consumer<String> listener = line -> { };

    public EventLogger() {
        try {
            Files.createDirectories(Path.of("logs"));
        } catch (IOException e) {
            System.out.println("Не удалось создать папку logs: " + e.getMessage());
        }
        // Имя файла содержит РЕАЛЬНОЕ время запуска, поэтому оно всегда уникально
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        file = Path.of("logs", "parking_" + stamp + ".txt");
    }

    /** Подключает окно сообщений. Строки, уже попавшие в журнал, показываются сразу. */
    public void setListener(Consumer<String> listener) {
        this.listener = listener;
        for (String line : history) {
            listener.accept(line);
        }
    }

    /** Строка вида: "01.01.2027 08:00:00. текст" */
    public void log(LocalDateTime time, String text) {
        writeLine(TimeFormat.format(time) + ". " + text);
    }

    /** Строка вида: "02.01.2027. Начало записей нового дня." */
    public void logDayStart(LocalDate day) {
        writeLine(day.format(DATE) + ". Начало записей нового дня.");
    }

    private void writeLine(String line) {
        history.add(line);
        try {
            Files.writeString(file, line + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            listener.accept("Ошибка записи в журнал: " + e.getMessage());
        }
        listener.accept(line);
    }
}
