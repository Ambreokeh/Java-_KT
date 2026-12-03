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

    public void setListener(Consumer<String> listener) {
        this.listener = listener;
        for (String line : history) {
            listener.accept(line);
        }
    }

    public void log(LocalDateTime time, String text) {
        writeLine(TimeFormat.format(time) + ". " + text);
    }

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
