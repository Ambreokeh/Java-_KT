package parking;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import parking.service.ParkingService;
import parking.service.SimClock;
import parking.ui.MainWindow;

/** Точка входа. Задание 3: сервис создаётся вместе с учебными часами. */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        SimClock clock = new SimClock();
        ParkingService service = new ParkingService(clock);
        MainWindow window = new MainWindow(service);
        stage.setTitle("Парковка аэропорта - Задание 3");
        stage.setScene(new Scene(window.createRoot(), 1050, 620));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
