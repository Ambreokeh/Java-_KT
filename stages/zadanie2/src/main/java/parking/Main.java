package parking;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import parking.service.ParkingService;
import parking.ui.MainWindow;

/** Точка входа. Задание 2: добавился ParkingService (въезд и выезд). */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        ParkingService service = new ParkingService();
        MainWindow window = new MainWindow(service);
        stage.setTitle("Парковка аэропорта - Задание 2");
        stage.setScene(new Scene(window.createRoot(), 1050, 620));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
