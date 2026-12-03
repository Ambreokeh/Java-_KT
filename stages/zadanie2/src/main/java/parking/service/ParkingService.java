package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;

import java.time.LocalDateTime;

/**
 * ЗАДАНИЕ 2. Въезд и выезд.
 * Пока время берём с обычных компьютерных часов (LocalDateTime.now()).
 * В Задании 3 заменим их на учебные.
 */
public class ParkingService {

    private final ParkingLot lot = new ParkingLot();

    /** Въезд. Возвращает true, если машина встала на место, и false, если место занято. */
    public boolean enter(String plate, int spotNumber) {
        return lot.park(plate, spotNumber, LocalDateTime.now());
    }

    /** Выезд. Освобождает место. Оплата считается ровно один раз - здесь. */
    public ExitResult exit(int spotNumber) {
        LocalDateTime now = LocalDateTime.now();
        ParkedCar car = lot.remove(spotNumber);
        if (car == null) {
            return null; // место и так было пустым
        }
        int fee = 0; // расчёт оплаты появится в Задании 4
        return new ExitResult(car, now, fee);
    }

    public ParkingLot getLot() { return lot; }
}
