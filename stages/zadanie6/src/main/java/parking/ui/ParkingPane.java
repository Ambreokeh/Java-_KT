package parking.ui;

import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import parking.model.ExitResult;
import parking.model.ParkingLot;
import parking.service.ParkingService;
import parking.service.PlateGenerator;

import java.util.Random;

/**
 * Главная рабочая область: поле автомобилей сверху, парковка снизу.
 * Здесь рисуются места и обрабатывается перетаскивание мышью.
 */
public class ParkingPane extends Pane {

    // ===== БЛОК 1. Размеры и положение (всё в одном месте, легко менять) =====
    private static final double SPOT_W = 120;
    private static final double SPOT_H = 68;
    private static final int SPOT_COLUMNS = 5;                       // 5 колонок x 4 ряда = 20 мест
    private static final double PARK_X = 20;
    private static final double PARK_Y = 210;
    private static final double PARK_W = SPOT_COLUMNS * SPOT_W;      // 600
    private static final double PARK_H = (ParkingLot.SPOT_COUNT / SPOT_COLUMNS) * SPOT_H; // 272

    private static final int FIELD_CARS = 12;
    private static final int FIELD_COLUMNS = 6;                      // 6 колонок x 2 ряда = 12 машин
    private static final double FIELD_X = 20;
    private static final double FIELD_Y = 35;
    private static final double FIELD_SLOT_W = 110;
    private static final double FIELD_SLOT_H = 70;

    // Границы парковки. Выезд = машина полностью вышла за этот прямоугольник.
    private final Bounds parkingBounds = new BoundingBox(PARK_X, PARK_Y, PARK_W, PARK_H);

    // ===== БЛОК 2. Поля класса =====
    private final ParkingService service;
    private final InfoPanel infoPanel;
    private final PlateGenerator plates = new PlateGenerator();
    private final Random random = new Random();
    private final Color[] carColors = {
            Color.CORNFLOWERBLUE, Color.INDIANRED, Color.MEDIUMSEAGREEN,
            Color.GOLDENROD, Color.MEDIUMPURPLE, Color.SLATEGRAY, Color.DARKORANGE
    };

    public ParkingPane(ParkingService service, InfoPanel infoPanel) {
        this.service = service;
        this.infoPanel = infoPanel;

        setPrefSize(PARK_X * 2 + PARK_W, PARK_Y + PARK_H + 20);
        drawField();
        drawParking();
        for (int slot = 0; slot < FIELD_CARS; slot++) {
            addCarToField(slot);
        }
    }

    // ===== БЛОК 3. Рисуем фон =====
    private void drawField() {
        Rectangle field = new Rectangle(FIELD_X - 10, FIELD_Y - 5,
                FIELD_COLUMNS * FIELD_SLOT_W + 20, 2 * FIELD_SLOT_H + 10);
        field.setFill(Color.web("#e8efe8"));
        field.setStroke(Color.GRAY);
        getChildren().add(field);

        Text title = new Text(FIELD_X - 10, FIELD_Y - 12, "Доступные автомобили");
        title.setFont(Font.font(14));
        getChildren().add(title);
    }

    private void drawParking() {
        Rectangle asphalt = new Rectangle(PARK_X, PARK_Y, PARK_W, PARK_H);
        asphalt.setFill(Color.web("#4a4f55"));
        getChildren().add(asphalt);

        Text title = new Text(PARK_X, PARK_Y - 8, "Парковка (20 мест)");
        title.setFont(Font.font(14));
        getChildren().add(title);

        for (int n = 1; n <= ParkingLot.SPOT_COUNT; n++) {
            Rectangle spot = new Rectangle(spotX(n), spotY(n), SPOT_W, SPOT_H);
            spot.setFill(Color.TRANSPARENT);
            spot.setStroke(Color.WHITE);
            getChildren().add(spot);

            Text number = new Text(spotX(n) + 5, spotY(n) + 14, String.valueOf(n));
            number.setFill(Color.WHITE);
            number.setFont(Font.font(12));
            getChildren().add(number);
        }
    }

    // ===== БЛОК 4. Вычисление координат =====
    /** Левый край места с номером n (нумерация с 1). */
    private double spotX(int n) {
        return PARK_X + ((n - 1) % SPOT_COLUMNS) * SPOT_W;
    }

    /** Верхний край места с номером n. */
    private double spotY(int n) {
        return PARK_Y + ((n - 1) / SPOT_COLUMNS) * SPOT_H;
    }

    /** Возвращает номер места, внутри которого находится точка (x, y), или 0. */
    private int findSpotAt(double x, double y) {
        for (int n = 1; n <= ParkingLot.SPOT_COUNT; n++) {
            boolean insideX = x >= spotX(n) && x < spotX(n) + SPOT_W;
            boolean insideY = y >= spotY(n) && y < spotY(n) + SPOT_H;
            if (insideX && insideY) {
                return n;
            }
        }
        return 0;
    }

    // ===== БЛОК 5. Создание машин на поле =====
    private void addCarToField(int slot) {
        CarView car = new CarView(plates.next(), carColors[random.nextInt(carColors.length)]);
        car.setFieldSlot(slot);

        double x = FIELD_X + (slot % FIELD_COLUMNS) * FIELD_SLOT_W + (FIELD_SLOT_W - CarView.WIDTH) / 2;
        double y = FIELD_Y + (slot / FIELD_COLUMNS) * FIELD_SLOT_H + (FIELD_SLOT_H - CarView.HEIGHT) / 2;
        car.setHome(x, y);
        moveHome(car);

        car.setOnMousePressed(e -> onPressed(car, e));
        car.setOnMouseDragged(e -> onDragged(car, e));
        car.setOnMouseReleased(e -> onReleased(car, e));
        getChildren().add(car);
    }

    private void moveHome(CarView car) {
        car.setLayoutX(car.getHomeX());
        car.setLayoutY(car.getHomeY());
    }

    // ===== БЛОК 6. Реакция на мышь =====
    /** Кнопку нажали: запоминаем, за какую точку схватили машину. */
    private void onPressed(CarView car, MouseEvent e) {
        if (e.getButton() != MouseButton.PRIMARY) return;
        Point2D p = sceneToLocal(e.getSceneX(), e.getSceneY());
        car.setDragOffset(p.getX() - car.getLayoutX(), p.getY() - car.getLayoutY());
        car.toFront(); // машина рисуется поверх остальных

        if (car.isParked()) {
            infoPanel.showSpot(car.getSpotNumber()); // выбор занятого места
        }
    }

    /** Мышь двигается с зажатой кнопкой: машина едет за курсором. */
    private void onDragged(CarView car, MouseEvent e) {
        if (e.getButton() != MouseButton.PRIMARY) return;
        Point2D p = sceneToLocal(e.getSceneX(), e.getSceneY());
        car.setLayoutX(p.getX() - car.getDragOffsetX());
        car.setLayoutY(p.getY() - car.getDragOffsetY());
    }

    /** Кнопку отпустили: решаем, что произошло - въезд, выезд или возврат. */
    private void onReleased(CarView car, MouseEvent e) {
        if (e.getButton() != MouseButton.PRIMARY) return;

        if (car.isParked()) {
            tryExit(car);
        } else {
            tryEnter(car);
        }
    }

    // ===== БЛОК 7. Въезд и выезд =====
    private void tryEnter(CarView car) {
        // Место выбираем по ЦЕНТРУ машины
        double centerX = car.getLayoutX() + CarView.WIDTH / 2;
        double centerY = car.getLayoutY() + CarView.HEIGHT / 2;
        int spot = findSpotAt(centerX, centerY);

        if (spot == 0) {
            moveHome(car); // не попали ни в одно место
            return;
        }

        if (!service.enter(car.getPlate(), spot)) {
            infoPanel.showMessage("Место №" + spot + " занято.\nМашина возвращается на поле.");
            moveHome(car);
            return;
        }

        // Успех: выравниваем машину по месту
        car.setSpotNumber(spot);
        car.setHome(spotX(spot) + (SPOT_W - CarView.WIDTH) / 2,
                    spotY(spot) + (SPOT_H - CarView.HEIGHT) / 2);
        moveHome(car);
        infoPanel.showSpot(spot);

        addCarToField(car.getFieldSlot()); // на поле появляется новая машина (снова 12)
    }

    private void tryExit(CarView car) {
        boolean fullyOutside = !parkingBounds.intersects(
                car.getLayoutX(), car.getLayoutY(), CarView.WIDTH, CarView.HEIGHT);

        if (!fullyOutside) {
            moveHome(car); // отпустили внутри парковки - возвращаем на своё место
            return;
        }

        ExitResult result = service.exit(car.getSpotNumber());
        getChildren().remove(car); // машина уехала
        infoPanel.showExit(result);
    }
}
