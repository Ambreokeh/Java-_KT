package parking.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import parking.model.ExitResult;
import parking.model.ParkedCar;
import parking.service.TimeFormat;
import parking.service.ParkingService;

import java.time.Duration;

/**
 * Панель справа: данные о выбранном месте, итог выезда или подсказка.
 */
public class InfoPanel extends VBox {

    private final ParkingService service;
    private final Label title = new Label("Информация");
    private final Label text = new Label();
    private int selectedSpot = 0; // 0 = ничего не выбрано

    public InfoPanel(ParkingService service) {
        this.service = service;

        setPadding(new Insets(10));
        setSpacing(8);
        setPrefWidth(300);
        setStyle("-fx-background-color: #f4f4f4; -fx-border-color: gray;");

        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        text.setWrapText(true);
        text.setFont(Font.font(14));
        text.setText("Нажмите на машину на парковке, чтобы увидеть её данные.");

        getChildren().addAll(title, text);
    }

    /** Показать данные занятого места (обновляются каждую 0,1 с через refresh). */
    public void showSpot(int spotNumber) {
        selectedSpot = spotNumber;
        refresh();
    }

    /** Показать итог выезда. */
    public void showExit(ExitResult r) {
        selectedSpot = 0;
        text.setText("Машина выехала\n\n"
                + "Автомобиль: " + r.car().plate() + "\n"
                + "Место: №" + r.car().spotNumber() + "\n"
                + "Въезд: " + TimeFormat.format(r.car().entryTime()) + "\n"
                + "Выезд: " + TimeFormat.format(r.exitTime()) + "\n"
                + "Оплачено: " + r.fee() + " ₽");
    }

    /** Показать обычное сообщение (например, "место занято"). */
    public void showMessage(String message) {
        selectedSpot = 0;
        text.setText(message);
    }

    /** Обновляет длительность и стоимость, пока выбрано занятое место. */
    public void refresh() {
        if (selectedSpot == 0) {
            return;
        }
        ParkedCar car = service.getLot().getCar(selectedSpot);
        if (car == null) { // машина уже уехала
            selectedSpot = 0;
            return;
        }
        Duration stay = Duration.between(car.entryTime(), service.getClock().now());
        text.setText("Место №" + selectedSpot + "\n\n"
                + "Автомобиль: " + car.plate() + "\n"
                + "Въезд: " + TimeFormat.format(car.entryTime()) + "\n"
                + "Стоит: " + formatDuration(stay) + "\n"
                + "Стоимость сейчас: " + service.currentFee(car) + " ₽");
    }

    private String formatDuration(Duration d) {
        return String.format("%d ч %02d мин %02d с", d.toHours(), d.toMinutesPart(), d.toSecondsPart());
    }
}
