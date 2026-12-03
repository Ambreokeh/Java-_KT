package parking.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import parking.service.ParkingService;
import parking.service.TimeFormat;

/**
 * Верхняя строка. Задание 3: справа вверху учебные дата и время.
 * (Счётчики и выручка появятся в Задании 5.)
 */
public class TopBar extends HBox {

    private final ParkingService service;
    private final Label clockLabel = new Label();

    public TopBar(ParkingService service) {
        this.service = service;

        setPadding(new Insets(10));
        setStyle("-fx-background-color: #dde6f0;");
        clockLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Region spacer = new Region();      // пустое растягивающееся место, прижимает часы вправо
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(spacer, clockLabel);
        update();
    }

    /** Обновляет надпись с часами. Вызывается по таймеру. */
    public void update() {
        clockLabel.setText(TimeFormat.format(service.getClock().now()));
    }
}
