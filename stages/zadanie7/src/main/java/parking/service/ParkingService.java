package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;
import parking.model.Statistics;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * "Мозг" программы. Склеивает вместе парковку, часы, оплату, статистику и журнал.
 * Интерфейс обращается только к этому классу и сам ничего не считает.
 */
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

    /** Въезд. Возвращает true, если машина встала на место. */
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

    /** Выезд. Освобождает место, считает оплату и записывает её ровно один раз. */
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

    /** Сколько машина должна заплатить, если уедет прямо сейчас. */
    public int currentFee(ParkedCar car) {
        return FeeCalculator.calculate(Duration.between(car.entryTime(), clock.now()));
    }

    /**
     * Если наступил новый день - подводит итог прошедшего дня в журнале.
     * Цикл while нужен на случай перемотки времени: пропущенные дни
     * (в том числе без выручки) тоже попадут в журнал.
     */
    public void checkNewDay() {
        LocalDate today = clock.now().toLocalDate();
        while (currentDay.isBefore(today)) {
            logger.log(currentDay.atTime(23, 59, 59), "Итог дня: " + summary());
            stats.resetDay();
            currentDay = currentDay.plusDays(1);
            logger.logDayStart(currentDay);
        }
    }

    /** Вызывается при закрытии окна: записывает промежуточный итог дня. */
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
