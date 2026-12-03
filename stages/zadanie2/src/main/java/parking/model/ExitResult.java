package parking.model;

import java.time.LocalDateTime;

public record ExitResult(ParkedCar car, LocalDateTime exitTime, int fee) {
}
