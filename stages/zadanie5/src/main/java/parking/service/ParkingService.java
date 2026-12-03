package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;
import parking.model.Statistics;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * ЗАДАНИЕ 5. Добавились статистика (счётчики, выручка) и смена суток.
 */
public class ParkingService {

    private final SimClock clock;
    private final ParkingLot lot = new ParkingLot();
    private final Statistics stats = new Statistics();
    private LocalDate currentDay; // учебные сутки, для которых считается "выручка за сутки"

    public ParkingService(SimClock clock) {
        this.clock = clock;
        this.currentDay = clock.now().toLocalDate();
    }

    public boolean enter(String plate, int spotNumber) {
        checkNewDay();
        if (!lot.park(plate, spotNumber, clock.now())) {
            return false;
        }
        stats.addEntry();
        return true;
    }

    public ExitResult exit(int spotNumber) {
        checkNewDay();
        LocalDateTime now = clock.now();
        ParkedCar car = lot.remove(spotNumber);
        if (car == null) {
            return null;
        }
        int fee = FeeCalculator.calculate(Duration.between(car.entryTime(), now));
        stats.addExit(fee); // вся оплата относится к дате выезда
        return new ExitResult(car, now, fee);
    }

    /** Сколько машина должна заплатить, если уедет прямо сейчас. */
    public int currentFee(ParkedCar car) {
        return FeeCalculator.calculate(Duration.between(car.entryTime(), clock.now()));
    }

    /** Если наступили новые сутки - обнуляем счётчики за сутки (выручка за запуск остаётся). */
    public void checkNewDay() {
        LocalDate today = clock.now().toLocalDate();
        while (currentDay.isBefore(today)) {
            stats.resetDay();
            currentDay = currentDay.plusDays(1);
        }
    }

    public ParkingLot getLot() { return lot; }
    public Statistics getStats() { return stats; }
    public SimClock getClock() { return clock; }
}
