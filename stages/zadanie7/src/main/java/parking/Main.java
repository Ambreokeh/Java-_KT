package parking;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import parking.service.EventLogger;
import parking.service.ParkingService;
import parking.service.SimClock;
import parking.ui.MainWindow;

/**
 * Точка входа. Создаёт объекты и показывает окно.
 */
public class Main extends Application {

    private ParkingService service;

    @Override
    public void start(Stage stage) {
        EventLogger logger = new EventLogger();
        SimClock clock = new SimClock();
        service = new ParkingService(clock, logger);

        MainWindow window = new MainWindow(service, logger);
        stage.setTitle("Парковка аэропорта");
        stage.setScene(new Scene(window.createRoot(), 1050, 760));
        stage.show();
    }

    /** JavaFX вызывает этот метод при закрытии окна. */
    @Override
    public void stop() {
        service.shutdown(); // записываем промежуточный итог дня
    }

    public static void main(String[] args) {
        launch(args);
    }
}
