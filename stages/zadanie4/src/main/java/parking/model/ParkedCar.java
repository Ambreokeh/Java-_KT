package parking.model;

import java.time.LocalDateTime;

public record ParkedCar(String plate, int spotNumber, LocalDateTime entryTime) {
}
