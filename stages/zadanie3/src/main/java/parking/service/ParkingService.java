package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;

import java.time.LocalDateTime;

/**
 * ЗАДАНИЕ 3. Теперь все события используют УЧЕБНОЕ время (clock.now()).
 */
public class ParkingService {

    private final SimClock clock;
    private final ParkingLot lot = new ParkingLot();

    public ParkingService(SimClock clock) {
        this.clock = clock;
    }

    public boolean enter(String plate, int spotNumber) {
        return lot.park(plate, spotNumber, clock.now());
    }

    public ExitResult exit(int spotNumber) {
        LocalDateTime now = clock.now();
        ParkedCar car = lot.remove(spotNumber);
        if (car == null) {
            return null;
        }
        int fee = 0; // расчёт оплаты появится в Задании 4
        return new ExitResult(car, now, fee);
    }

    public ParkingLot getLot() { return lot; }
    public SimClock getClock() { return clock; }
}
