package parking.service;

import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.model.ParkingLot;

import java.time.LocalDateTime;

public class ParkingService {

    private final ParkingLot lot = new ParkingLot();
    
    public boolean enter(String plate, int spotNumber) {
        return lot.park(plate, spotNumber, LocalDateTime.now());
    }

    public ExitResult exit(int spotNumber) {
        LocalDateTime now = LocalDateTime.now();
        ParkedCar car = lot.remove(spotNumber);
        if (car == null) {
            return null; // место и так было пустым
        }
        int fee = 0;
        return new ExitResult(car, now, fee);
    }

    public ParkingLot getLot() { return lot; }
}
