package parking.model;

import java.time.LocalDateTime;

/**
 * Состояние парковки: какие места заняты и кем.
 * Здесь НЕТ ни интерфейса, ни денег - только места и машины.
 * Места нумеруются с 1 до 20.
 */
public class ParkingLot {

    public static final int SPOT_COUNT = 20;

    // Массив из 21 элемента: ячейка 0 не используется, чтобы номер места = индекс.
    // null означает "место свободно".
    private final ParkedCar[] spots = new ParkedCar[SPOT_COUNT + 1];

    public boolean isFree(int spotNumber) {
        return spots[spotNumber] == null;
    }

    /** Ставит машину на место. Возвращает false, если место занято. */
    public boolean park(String plate, int spotNumber, LocalDateTime entryTime) {
        if (!isFree(spotNumber)) {
            return false;
        }
        spots[spotNumber] = new ParkedCar(plate, spotNumber, entryTime);
        return true;
    }

    /** Убирает машину с места и возвращает её (или null, если место было пустым). */
    public ParkedCar remove(int spotNumber) {
        ParkedCar car = spots[spotNumber];
        spots[spotNumber] = null;
        return car;
    }

    public ParkedCar getCar(int spotNumber) {
        return spots[spotNumber];
    }

    public int occupiedCount() {
        int count = 0;
        for (int i = 1; i <= SPOT_COUNT; i++) {
            if (spots[i] != null) {
                count++;
            }
        }
        return count;
    }

    public int freeCount() {
        return SPOT_COUNT - occupiedCount();
    }
}
