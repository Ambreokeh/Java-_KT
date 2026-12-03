package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;
import parking.model.Statistics;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ParkingService {

    private final SimClock clock;
    private final EventLogger logger;
    private final ParkingLot lot = new ParkingLot();
    private final Statistics stats = new Statistics();
    private LocalDate currentDay; // учебные сутки, для которых сейчас ведутся записи

    public ParkingService(SimClock clock, EventLogger logger) {
        this.clock = clock;
        this.logger = logger;
        this.currentDay = clock.now().toLocalDate();
        logger.logDayStart(currentDay);
    }

    public boolean enter(String plate, int spotNumber) {
        checkNewDay();
        LocalDateTime now = clock.now();
        if (!lot.park(plate, spotNumber, now)) {
            return false; // место занято
        }
        stats.addEntry();
        logger.log(now, "Автомобиль " + plate + " заехал на место №" + spotNumber + ".");
        return true;
    }

    public ExitResult exit(int spotNumber) {
        checkNewDay();
        LocalDateTime now = clock.now();
        ParkedCar car = lot.remove(spotNumber);
        if (car == null) {
            return null; // место и так было пустым
        }
        int fee = FeeCalculator.calculate(Duration.between(car.entryTime(), now));
        stats.addExit(fee);
        logger.log(now, "Автомобиль " + car.plate() + " выехал. Въезд: "
                + TimeFormat.format(car.entryTime()) + ". Оплачено: " + fee + " ₽.");
        return new ExitResult(car, now, fee);
    }

    public int currentFee(ParkedCar car) {
        return FeeCalculator.calculate(Duration.between(car.entryTime(), clock.now()));
    }
    
    public void checkNewDay() {
        LocalDate today = clock.now().toLocalDate();
        while (currentDay.isBefore(today)) {
            logger.log(currentDay.atTime(23, 59, 59), "Итог дня: " + summary());
            stats.resetDay();
            currentDay = currentDay.plusDays(1);
            logger.logDayStart(currentDay);
        }
    }

    public void shutdown() {
        logger.log(clock.now(), "Промежуточный итог дня: " + summary());
    }

    private String summary() {
        return "въехало " + stats.getEntriesToday() + ", выехало " + stats.getExitsToday()
                + ". Выручка: " + stats.getRevenueToday() + " ₽.";
    }

    public ParkingLot getLot() { return lot; }
    public Statistics getStats() { return stats; }
    public SimClock getClock() { return clock; }
}
