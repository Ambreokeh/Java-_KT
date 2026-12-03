package parking.model;

import java.time.LocalDateTime;

/** Итог выезда: кто уехал, когда и сколько заплатил. */
public record ExitResult(ParkedCar car, LocalDateTime exitTime, int fee) {
}
