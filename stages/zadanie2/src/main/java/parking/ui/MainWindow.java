package parking.ui;

import javafx.geometry.Insets;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import parking.service.ParkingService;

/**
 * Собирает главное окно: слева парковка, справа панель сообщений.
 */
public class MainWindow {

    private final ParkingService service;
    private final InfoPanel infoPanel = new InfoPanel();

    public MainWindow(ParkingService service) {
        this.service = service;
    }

    public BorderPane createRoot() {
        ParkingPane parkingPane = new ParkingPane(service, infoPanel);

        VBox rightColumn = new VBox(10, infoPanel);
        rightColumn.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(parkingPane);
        root.setRight(rightColumn);
        return root;
    }
}
