package parking;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import parking.ui.ParkingPane;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Парковка аэропорта - Задание 1");
        stage.setScene(new Scene(new ParkingPane(), 700, 540));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
