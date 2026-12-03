package parking.ui;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import parking.model.ParkingLot;
import parking.service.PlateGenerator;

import java.util.Random;

/**
 * ЗАДАНИЕ 1. Рисуем парковку (20 мест) и поле с 12 автомобилями.
 * Пока машины только стоят на месте: перетаскивание появится в Задании 2.
 */
public class ParkingPane extends Pane {

    // ===== БЛОК 1. Размеры и положение (всё в одном месте, легко менять) =====
    private static final double SPOT_W = 120;
    private static final double SPOT_H = 68;
    private static final int SPOT_COLUMNS = 5;                       // 5 колонок x 4 ряда = 20 мест
    private static final double PARK_X = 20;
    private static final double PARK_Y = 210;
    private static final double PARK_W = SPOT_COLUMNS * SPOT_W;
    private static final double PARK_H = (ParkingLot.SPOT_COUNT / SPOT_COLUMNS) * SPOT_H;

    private static final int FIELD_CARS = 12;
    private static final int FIELD_COLUMNS = 6;                      // 6 колонок x 2 ряда = 12 машин
    private static final double FIELD_X = 20;
    private static final double FIELD_Y = 35;
    private static final double FIELD_SLOT_W = 110;
    private static final double FIELD_SLOT_H = 70;

    // ===== БЛОК 2. Поля класса =====
    private final PlateGenerator plates = new PlateGenerator(); // выдаёт неповторяющиеся номера
    private final Random random = new Random();
    private final Color[] carColors = {
            Color.CORNFLOWERBLUE, Color.INDIANRED, Color.MEDIUMSEAGREEN,
            Color.GOLDENROD, Color.MEDIUMPURPLE, Color.SLATEGRAY, Color.DARKORANGE
    };

    public ParkingPane() {
        setPrefSize(PARK_X * 2 + PARK_W, PARK_Y + PARK_H + 20);
        drawField();
        drawParking();
        for (int slot = 0; slot < FIELD_CARS; slot++) {
            addCarToField(slot); // ровно 12 машин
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

    // ===== БЛОК 5. Создание машины в ячейке поля =====
    /** Создаёт новую машину со случайным номером и ставит её в ячейку поля (0..11). */
    private void addCarToField(int slot) {
        CarView car = new CarView(plates.next(), carColors[random.nextInt(carColors.length)]);
        car.setFieldSlot(slot);

        double x = FIELD_X + (slot % FIELD_COLUMNS) * FIELD_SLOT_W + (FIELD_SLOT_W - CarView.WIDTH) / 2;
        double y = FIELD_Y + (slot / FIELD_COLUMNS) * FIELD_SLOT_H + (FIELD_SLOT_H - CarView.HEIGHT) / 2;
        car.setHome(x, y);
        car.setLayoutX(x);
        car.setLayoutY(y);
        getChildren().add(car);
    }
}
