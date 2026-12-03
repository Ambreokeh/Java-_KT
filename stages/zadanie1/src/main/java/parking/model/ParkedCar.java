package parking.model;

import java.time.LocalDateTime;

/**
 * Автомобиль, стоящий на парковке.
 * record - это короткая запись класса, который только хранит данные.
 */
public record ParkedCar(String plate, int spotNumber, LocalDateTime entryTime) {
}
