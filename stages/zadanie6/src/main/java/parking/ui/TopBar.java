package parking.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import parking.model.ParkingLot;
import parking.model.Statistics;
import parking.service.TimeFormat;
import parking.service.ParkingService;

/**
 * Верхняя строка: счётчики и выручка слева, учебные дата и время справа.
 */
public class TopBar extends HBox {

    private final ParkingService service;
    private final Label freeLabel = new Label();
    private final Label occupiedLabel = new Label();
    private final Label revenueDayLabel = new Label();
    private final Label revenueTotalLabel = new Label();
    private final Label clockLabel = new Label();

    public TopBar(ParkingService service) {
        this.service = service;

        setPadding(new Insets(10));
        setSpacing(25);
        setStyle("-fx-background-color: #dde6f0;");

        Font font = Font.font("Arial", FontWeight.BOLD, 15);
        freeLabel.setFont(font);
        occupiedLabel.setFont(font);
        revenueDayLabel.setFont(font);
        revenueTotalLabel.setFont(font);
        clockLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Region spacer = new Region();      // пустое растягивающееся место, прижимает часы вправо
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(freeLabel, occupiedLabel, revenueDayLabel, revenueTotalLabel, spacer, clockLabel);
        update();
    }

    /** Обновляет все надписи. Вызывается по таймеру. */
    public void update() {
        ParkingLot lot = service.getLot();
        Statistics stats = service.getStats();

        freeLabel.setText("Свободно: " + lot.freeCount());
        occupiedLabel.setText("Занято: " + lot.occupiedCount());
        revenueDayLabel.setText("Выручка за сутки: " + stats.getRevenueToday() + " ₽");
        revenueTotalLabel.setText("Выручка за запуск: " + stats.getRevenueTotal() + " ₽");
        clockLabel.setText(TimeFormat.format(service.getClock().now()));
    }
}
