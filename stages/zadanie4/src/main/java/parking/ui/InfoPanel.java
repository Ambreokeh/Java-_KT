package parking.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import parking.model.ExitResult;
import parking.service.TimeFormat;

/**
 * Панель справа: сообщения пользователю.
 * (Выбор занятого места с ценой появится в Задании 5.)
 */
public class InfoPanel extends VBox {

    private final Label title = new Label("Информация");
    private final Label text = new Label();

    public InfoPanel() {
        setPadding(new Insets(10));
        setSpacing(8);
        setPrefWidth(300);
        setStyle("-fx-background-color: #f4f4f4; -fx-border-color: gray;");

        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        text.setWrapText(true);
        text.setFont(Font.font(14));
        text.setText("Перетащите машину на свободное место.");

        getChildren().addAll(title, text);
    }

    /** Показать обычное сообщение (например, "место занято"). */
    public void showMessage(String message) {
        text.setText(message);
    }

    /** Показать итог выезда. */
    public void showExit(ExitResult r) {
        text.setText("Машина выехала\n\n"
                + "Автомобиль: " + r.car().plate() + "\n"
                + "Место: №" + r.car().spotNumber() + "\n"
                + "Въезд: " + TimeFormat.format(r.car().entryTime()) + "\n"
                + "Выезд: " + TimeFormat.format(r.exitTime()) + "\n"
                + "Оплачено: " + r.fee() + " ₽");
    }
}
