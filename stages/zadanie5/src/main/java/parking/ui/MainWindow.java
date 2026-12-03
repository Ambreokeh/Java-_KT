package parking.ui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import parking.service.ParkingService;

/**
 * Собирает главное окно и запускает таймер обновления.
 * Задание 5: таймер ещё и проверяет смену суток и обновляет данные о выбранном месте.
 */
public class MainWindow {

    private final ParkingService service;
    private final TopBar topBar;
    private final InfoPanel infoPanel;
    private Timeline timer; // поле, чтобы таймер не удалился сборщиком мусора

    public MainWindow(ParkingService service) {
        this.service = service;
        this.topBar = new TopBar(service);
        this.infoPanel = new InfoPanel(service);
    }

    public BorderPane createRoot() {
        ParkingPane parkingPane = new ParkingPane(service, infoPanel);

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(parkingPane);
        root.setRight(createRightColumn());

        startTimer();
        return root;
    }

    /** Правая колонка: информация + кнопки перемотки для проверки длинных стоянок. */
    private VBox createRightColumn() {
        Button plusHour = new Button("+1 час");
        plusHour.setOnAction(e -> service.getClock().skip(java.time.Duration.ofHours(1)));

        Button plusDay = new Button("+1 сутки");
        plusDay.setOnAction(e -> service.getClock().skip(java.time.Duration.ofDays(1)));

        VBox box = new VBox(10, infoPanel, new Label("Проверка (перемотка времени):"), plusHour, plusDay);
        box.setPadding(new Insets(10));
        return box;
    }

    /** Таймер: 10 раз в секунду обновляет экран. */
    private void startTimer() {
        timer = new Timeline(new KeyFrame(Duration.millis(100), e -> tick()));
        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();
    }

    private void tick() {
        service.checkNewDay();
        topBar.update();
        infoPanel.refresh();
    }
}
